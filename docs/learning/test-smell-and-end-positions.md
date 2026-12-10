# 학습 기록 — 테스트 bad smell이 알려준 설계 결함: EndPositions 도입기

step2 `LadderGame.play()` 테스트에서 발견한 bad smell이, 사실은 테스트가 아니라
**프로덕션 설계의 결함 신호**였고, 이를 중간 도메인 값(EndPositions) 도입으로 해소한 기록.

> **이후 변경**: 이 문서의 EndPositions 코드는 `List<Integer>` 기준이다. 이후 위치 자체를
> Position 값 객체(음수 불가 + left/right 행위)로 포장해 현재는 `List<Position>`을 보유한다.
> 문서의 논지(중간 개념의 일급화, 순열 불변식)는 그대로 유효하다.

---

## 1. 발단 — 문제의 테스트 코드

```java
@Test
@DisplayName("play가 모든 참여자를 사다리에 태워 게임 결과를 반환한다")
void play() {
    // 도착 위치: pobi(0)→2, honux(1)→0, crong(2)→3, jk(3)→1   ← ⚠️ 신호 1
    Participants participants = new Participants("pobi,honux,crong,jk");
    Ladder ladder = new Ladder(
            new Line(true, false, true),                          // ← ⚠️ 신호 2
            new Line(false, true, false));
    Prizes prizes = new Prizes("꽝,5000,꽝,3000");
    LadderGame ladderGame = new LadderGame(participants, ladder, prizes);

    GameResult gameResult = ladderGame.play();

    assertThat(gameResult.all()).containsExactly(
            entry(new Name("pobi"), new Prize("꽝")),             // ← ⚠️ 신호 3
            entry(new Name("honux"), new Prize("꽝")),
            entry(new Name("crong"), new Prize("3000")),
            entry(new Name("jk"), new Prize("5000")));
}
```

## 2. 느꼈던 bad smell

- **신호 1 — 주석 없이는 읽히지 않는 테스트 (미스터리 게스트)**:
  기대값(`pobi → 꽝`)이 왜 맞는지 알려면 boolean 배열을 머릿속에서 사다리 그림으로
  변환하고 4명의 경로를 손으로 추적해야 한다. 그 계산 과정이 테스트 밖(작성자의 머릿속)에
  있고, 주석은 코드가 바뀌어도 함께 바뀌지 않는 거짓말 후보다.
- **신호 2 — 하위 도메인 테스트의 중복**: 같은 사다리의 도착 위치는 `LadderTest.climb`이
  이미 검증하고 있다. LadderGame의 고유 책임은 "이름↔결과를 잇는 배선"인데,
  테스트가 경로 추적까지 다시 요구한다.
- **신호 3 — 내부 로직 변경에 깨지는 테스트**: `Line.move`의 이동 규칙이 바뀌면
  play()는 한 줄도 안 바뀌었는데 이 테스트가 깨진다. 실패가 fixture(하위 도메인 의미론)
  때문인지 play()의 배선 때문인지 테스트만 보고 구분할 수 없다.

## 3. 원인 분석 — 문제의 지점은 테스트가 아니라 프로덕션 코드

검토 과정에서 시도한 해법과 한계:

- **스냅샷 기대값** (test-rule): 이미 지키고 있었다. 스냅샷은 "기대값을 프로덕션 로직으로
  계산하는 동어반복"을 막아줄 뿐, 기대값이 **협력 객체의 의미론에서 유도되는 결합**
  자체는 없애지 못한다.
- **테스트 더블** (Ladder를 가짜로): 실패 위치는 고립되지만, 테스트만을 위한 추상화가
  필요하고 가짜와 실물이 어긋나면 "테스트는 통과하는데 통합은 깨지는" 상태가 가능하다.

진짜 원인은 play()가 **두 가지 일을 한 메서드에서** 하고 있었다는 것:

```java
// 리팩터링 전 LadderGame
public GameResult play() {
    Map<Name, Prize> result = new LinkedHashMap<>();
    for (int position = 0; position < participants.count(); position++) {
        result.put(participants.nameAt(position),
                prizes.prizeAt(ladder.climb(position)));   // ← 문제의 지점
        //                     ~~~~~~~~~~~~~~~~~~~~~~
        // 일 1: 사다리를 타서 도착 위치 계산 (Line 의미론에 의존)
        // 일 2: 이름 ↔ 도착 위치의 결과 매핑 (LadderGame의 고유 책임)
        // → "도착 위치"라는 중간 값이 암시적이라, 일 2만 따로 검증할 방법이 없다
    }
    return new GameResult(result);
}
```

**"매핑만 검증하고 싶은데 사다리를 타야만 한다"는 테스트의 불편함은,
"도착 위치"라는 도메인 개념이 코드에 이름 없이 숨어 있다는 설계 신호**였다.

## 4. 설계 수정 — 중간 개념을 일급 도메인 값으로

1차 시도는 `List<Integer>`를 그대로 주고받는 것이었으나 기각:
원시 리스트는 불변식이 없어 받는 쪽(GameResult)이 유효성을 보장받지 못한다.
그리고 도착 위치에는 실재하는 불변식이 있다 — **사다리 타기는 자리 섞기이므로
결과는 0~n-1의 순열**이어야 한다 (중복 도착·범위 밖은 존재 불가능한 값).

→ domain-rule "값의 유효 범위가 도메인에 정해져 있다면 그 범위를 생성 시점에
보장하는 도메인 타입으로 반환한다"에 따라 **EndPositions 값 객체** 도입.

```java
// 신규: EndPositions — 생성 시점에 '유효한 사다리 결과'임을 보장
public class EndPositions {
    private final List<Integer> positions;

    public EndPositions(List<Integer> positions) {
        validatePermutation(positions);          // 0..n-1이 정확히 한 번씩
        this.positions = List.copyOf(positions);
    }
    public int positionAt(int startPosition) { ... }
}

// Ladder — 도착 위치 계산의 주인 (LadderTest에서 검증)
public EndPositions endPositions(int participantCount) {
    return new EndPositions(IntStream.range(0, participantCount)
            .map(this::climb).boxed().toList());
}

// GameResult — 매핑의 주인. 부생성자가 zip 변환만 담당 (GameResultTest에서 검증)
public GameResult(Participants participants, EndPositions endPositions, Prizes prizes) {
    this(zip(participants, endPositions, prizes));
}

// LadderGame — 순수 위임으로 전락 (좋은 의미). 단위 테스트 대상에서 제외
public GameResult play() {
    return new GameResult(participants, ladder.endPositions(participants.count()), prizes);
}
```

## 5. 수정 후 테스트 — smell이 사라진 모습

```java
// GameResultTest — 사다리도 Line도 등장하지 않는다
@Test
@DisplayName("참여자·도착 위치·실행 결과로 게임 결과를 생성한다")
void createFromEndPositions() {
    GameResult gameResult = new GameResult(
            new Participants("pobi,honux"),
            new EndPositions(1, 0),              // 도착 위치를 '그냥 데이터'로 제공
            new Prizes("꽝,5000"));

    assertThat(gameResult.all()).containsExactly(
            entry(new Name("pobi"), new Prize("5000")),
            entry(new Name("honux"), new Prize("꽝")));
}
```

- 주석 불필요 — `EndPositions(1, 0)`은 "둘이 자리를 바꿨다"로 바로 읽힌다 (신호 1 해소)
- 경로 추적 없음 — 도착 위치 계산은 LadderTest의 책임으로 남는다 (신호 2 해소)
- **Line.move 규칙이 어떻게 바뀌어도 이 테스트는 깨지지 않는다** (신호 3 해소)

책임과 테스트의 최종 분포:

| 책임 | 객체 | 테스트 |
|---|---|---|
| 한 층 이동 | Line.move | LineTest |
| 도착 위치 계산 | Ladder.endPositions | LadderTest |
| 결과가 순열이라는 불변식 | EndPositions | EndPositionsTest |
| 이름↔결과 매핑 | GameResult 부생성자 | GameResultTest (데이터만으로) |
| 조립 | LadderGame.play | 단위 테스트 없음 (단순 위임) + 반복 호출 가드 |

## 6. 배운 것

- **테스트가 쓰기/읽기 어려우면 테스트 기술이 아니라 프로덕션 설계를 먼저 의심한다.**
  "A만 검증하고 싶은데 B를 거쳐야 한다"는 A와 B 사이에 이름 없는 개념이 숨어 있다는 뜻이다.
- 중간 개념을 꺼낼 때는 원시 타입이 아니라 **불변식을 가진 도메인 값**으로 꺼낸다.
  호출부가 유효성을 고민하지 않게 되고, 불변식(순열)이 타입으로 문서화된다.
- 상위 객체가 단순 위임이 되면 테스트가 줄어드는 게 아니라 **테스트가 제자리를 찾는 것**이다
  (test-rule: 단순 위임은 하위에서 검증).
- 덤: 겹침 금지(Line)가 왜 필요한지가 타입으로 증명된다 — 라인이 겹치면 두 사람이
  같은 곳에 도착하고, 그 결과는 EndPositions 생성자를 통과하지 못한다.