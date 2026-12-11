# 학습 기록 — 조합(Composition)으로 행위 재배치: Height 순수화

공유 커널(enginecore)의 `Height`가 특정 엔진 구현체의 `Line`을 알던 문제를,
**"구현체 관련 행위는 core 값 객체를 조합한 구현체의 도메인 객체가 가진다"**는
원칙으로 해소한 기록.

---

## 1. 문제 — core의 값 객체가 구현체의 행위를 들고 있었다

리팩터링 전 `Height`는 값(높이)과 함께 "높이만큼 Line을 생성한다"는 행위를 갖고 있었다.

```java
// before — enginecore/Height.java
public class Height {

    private final int value;
    ...

    public List<Line> generateLines(Supplier<Line> lineSupplier) {   // ⚠️ Line은 lineengine의 내부 자료구조
        return Stream.generate(lineSupplier)
                .limit(value)
                .toList();
    }
}
```

도메인이 하나일 때는 자연스러운 tell-don't-ask였다(getter 없이 행위를 시킴).
그러나 엔진이 `lineengine`(Line = `List<Boolean>`)과 `rungengine`(가로대 = `Set<Integer>`)
둘로 갈라지는 순간, 이 메서드는 두 가지 문제를 만든다.

1. **의존 방향 위반**: 공유 커널인 `Height`가 한 팀(lineengine)의 내부 타입 `Line`을 import한다.
   `lineengine → enginecore` 의존과 합쳐져 **순환 의존**이 되고, 엔진 팀 A가 `Line`을 수정하면
   공유 커널이 깨진다.
2. **다른 팀은 재사용 불가**: rungengine은 `Line`이 아니라 `Set<Integer>`를 높이만큼 만들어야
   하므로 `generateLines`를 쓸 수 없다. 공유 커널에 있지만 공유되지 않는 메서드다.

문제의 본질은 메서드의 **위치**다. "높이만큼 반복한다"에서 **무엇을** 반복 생성하는지는
구현체만 아는 지식인데, 그 행위가 구현체를 모르는 core에 놓여 있었다.

## 2. 해법 — 행위를 구현체로 보내고, core는 값만 남긴다

### 2-1. Height: 검증 + value()만 남은 순수 값 객체

```java
// after — enginecore/Height.java (import nextstep.* 전무)
public class Height {

    private static final int MINIMUM_VALUE = 1;

    private final int value;

    public Height(int value) {
        validateMinimum(value);
        this.value = value;
    }

    private void validateMinimum(int value) {
        if (value < MINIMUM_VALUE) {
            throw new IllegalArgumentException("사다리 높이는 " + MINIMUM_VALUE + " 이상이어야 합니다.");
        }
    }

    public int value() {
        return value;
    }
}
```

`generateLines`가 사라지면서 `Line`·`Supplier`·`Stream` import가 모두 제거됐다.
남은 책임은 **정말 구현체와 무관한 것**뿐이다: "높이는 1 이상"이라는 불변식과 값 자체.

### 2-2. Ladder(lineengine): Height를 조합해 "Line을" 높이만큼 생성

반복 생성 행위는 무엇을 만드는지 아는 쪽 — 각 엔진의 사다리 객체 — 로 이동했다.
`Ladder`는 `Height`를 **생성자 인자로 조합(has-a)** 받아 자기 자료구조를 만든다.

```java
// before — 반복을 Height에게 위임 (Height가 Line을 알아야 했던 원인)
public Ladder(Height height, Participants participants, LineGenerator lineGenerator) {
    this(height.generateLines(() -> new Line(participants, lineGenerator)));
}

// after — 반복을 Ladder가 직접 수행, Height에게는 값만 묻는다
public Ladder(Height height, Participants participants, LineGenerator lineGenerator) {
    this(IntStream.range(0, height.value())
            .mapToObj(row -> new Line(participants, lineGenerator))
            .toList());
}
```

### 2-3. RungLadder(rungengine): 같은 모양으로 "가로대 집합을" 높이만큼 생성

```java
// rungengine/RungLadder.java — Set<Integer> 행을 높이만큼 생성
public RungLadder(Height height, int width, LineGenerator lineGenerator) {
    this(width, IntStream.range(0, height.value())
            .mapToObj(row -> generateRungRow(width, lineGenerator))
            .toList());
}
```

두 엔진이 **완전히 대칭**이 됐다: 각자 `Height`를 조합받아, 각자의 자료구조
(`List<Line>` vs `List<Set<Integer>>`)를 높이만큼 생성한다. core는 둘 다 모른다.

### 2-4. HeightTest: core 테스트가 core만으로 돈다

```java
// before — core 테스트가 lineengine.Line 없이는 컴파일 불가
@Test
@DisplayName("높이만큼 Line을 생성한다")
void generateLines() {
    Height height = new Height(3);
    Line line = new Line(true);                    // ⚠️ import nextstep.ladder.lineengine.Line

    assertThat(height.generateLines(() -> line)).containsExactly(line, line, line);
}

// after — Height의 남은 책임(값)만 검증
@Test
@DisplayName("높이 값을 반환한다")
void value() {
    Height height = new Height(3);

    assertThat(height.value()).isEqualTo(3);
}
```

반복 생성의 검증은 사라진 게 아니라 **행위가 이동한 곳의 테스트로 흡수**됐다 —
`LadderTest`·`RungLadderTest`가 "높이만큼 줄이 생긴다"를 각자의 자료구조로 검증한다.

## 3. 위임 관계 정리

| 책임 | before | after |
|---|---|---|
| 높이 불변식 검증 (≥1) | Height | Height (유지) |
| 높이만큼 **Line** 생성 | Height (`generateLines`) | **Ladder** (lineengine) |
| 높이만큼 **가로대 집합** 생성 | 불가능 (중복 구현) | **RungLadder** (rungengine) |
| 반복 횟수 제공 | — (getter 없음) | Height.`value()` |

의존 방향 변화:

```
before:  enginecore(Height) ──▶ lineengine(Line)   ← 순환!
         lineengine ──▶ enginecore

after:   lineengine(Ladder)   ──▶ enginecore(Height)
         rungengine(RungLadder) ──▶ enginecore(Height)   ← 단방향만 남음
```

## 4. 이 설계의 이름

- **조합(Composition)** — 구현체의 도메인 객체가 core 값 객체를 has-a로 받아 자기 행위에 사용한다.
  GoF의 "상속보다 조합" 원칙의 적용.
- **DDD의 Shared Kernel(공유 커널)** — 여러 팀이 공유하는 core 모델은 최소한의 안정적인 것만 담고,
  팀별 행위는 각자의 경계 안에서 커널 타입을 조합해 만든다.
- **GRASP의 Information Expert** — 행위는 그 행위에 필요한 지식(무엇을 반복 생성하는가)을
  가진 객체에 둔다.

## 5. 트레이드오프 — getter 노출과 코드 중복

**`value()` getter**: 기존 Height는 getter가 없었다("값을 꺼내지 말고 행위를 시켜라").
조합 구조에서는 구현체가 반복 횟수를 알아야 하므로 `value()`를 열었다.
불변 값 객체가 자기 값을 읽기 전용으로 노출하는 것은 허용 가능한 선으로 판단했다 —
setter도 가변 상태도 없으므로 노출로 인한 불변식 훼손 경로가 없다.

**반복 루프의 중복**: `IntStream.range(0, height.value()).mapToObj(...)`가 두 엔진에
두 번 등장한다. 그러나 각자 **무엇을** 만드는지가 다르므로 형태만 같은 우연한 중복이지
지식의 중복이 아니다. 이를 한 곳에 합치려던 시도(generateLines)가 오히려
순환 의존이라는 더 비싼 결합을 만들었다. **core가 구현체를 모른다는 성질이
반복문 한 줄의 절약보다 중요하다.**