# Object Graph — 2단계 사다리(게임 실행)

1단계에서 만든 객체는 그대로 두고, 사다리를 **타는 계산**과 결과를 **이름에 붙이는 일**을 더한다.

## 의존 방향

```
view.InputView  ─┐
view.ResultView ─┴─▶ domain.GameResult ──▶ domain.Name
                                       └─▶ domain.Prize
                     domain.Ladder ──▶ domain.Line ──▶ domain.Direction
                     domain.Prizes ──▶ domain.Prize
                     domain.Players ──▶ domain.Name
                     domain.Height

nextstep.ladder.RandomRungGenerator  (BooleanSupplier 구현, domain 밖)
```

순환 없음. `domain` 은 `view` 를 참조하지 않는다.
`Ladder` 와 `Prizes` 는 서로를 모른다. 둘은 `GameResult.of()` 의 인자로만 만난다.

## 핵심 모델 — 사다리는 자리 → 자리 함수다

사다리는 사람도 상품도 모른다. 아는 것은 "0번 자리에서 출발하면 2번 자리로 나온다" 뿐이다.
이름은 **출발 자리**에 붙은 라벨, 상품은 **도착 자리**에 붙은 라벨이다.

```
이름:   pobi(0)  honux(1)  crong(2)  jk(3)
                  사다리 = 0→0, 1→3, 2→2, 3→1
상품:   꽝(0)    5000(1)   꽝(2)     3000(3)
```

한 칸의 이동은 `directions.get(position)` 하나만 보면 된다.
`RIGHT` 는 i↔i+1 발판이고 `LEFT` 는 i-1↔i 발판인데, 1단계에서 "오른쪽 다음은 반드시 왼쪽"으로
묶어 둔 덕에 두 사람이 같은 발판을 서로 반대편에서 본다. 발판을 따로 들고 있을 필요가 없다.

미션 예시(4명 5높이)로 검증했다. `pobi→0(꽝) honux→3(3000) crong→2(꽝) jk→1(5000)` 로
문서의 출력과 일치한다.

## 조립

```java
GameResult.of(players, ladder, prizes)
```

**세 개가 만나는 유일한 지점이다.** 참여자 수와 실행 결과 수가 같은지도 여기서만 검사할 수 있다.

파라미터가 셋인 것은 규칙 7 위반이 아니다. 규칙 7은 인스턴스 변수를 제한하고, 이 셋은 호출이
끝나면 사라지는 인자다. 셋을 필드로 들고 있는 `LadderGame` 을 만들면 그 필드를 쓰는 메서드가
하나뿐이라 — 상태가 아니라 인자다 — 그쪽이 오히려 규칙 7이 막으려는 모양이다.

한때 순열을 `Positions` 로 꺼내 `prizes.reorderBy(ladder.ride())` 로 파라미터를 둘로 줄였다가
되돌렸다. 파라미터 개수는 규칙이 아닌데 그걸 기준처럼 삼았기 때문이다. 클래스 하나와 검증 지점
하나가 늘고 얻는 것은 `ride(int)` 를 감추는 것뿐이라 수지가 맞지 않았다.
`Positions` 가 제값을 하는 시점은 사다리 구현이 갈리는 3단계(인터페이스)다.

## 더하는 객체

### 1. `Prize`

상품 하나. 원시값 포장. record.

- 가진 것: 상품 문자열
- 할 수 있는 것: 빈 값을 거절한다 / 자기 값을 알려준다
- 의존: 없음

길이는 제한하지 않는다. 요구사항에 없다.

### 2. `Prizes`

실행 결과들. 일급 컬렉션.

- 가진 것: `Prize` 목록
- 할 수 있는 것: 쉼표로 구분된 문자열에서 만들어진다 / 개수를 센다 / 자리의 상품을 준다
- 의존: `Prize`

### 3. `GameResult`

참여자별 실행 결과. 일급 컬렉션.

- 가진 것: `Map<Name, Prize>` (입력 순서를 지키는 `LinkedHashMap`)
- 할 수 있는 것: 참여자·사다리·상품으로 만들어진다 / 이름으로 찾는다 / 전체를 준다
- 의존: `Name`, `Prize`

## 고치는 객체

### `Direction` — 이동을 더한다

```java
LEFT(-1), RIGHT(1), STRAIGHT(0);

public int move(int position) {
    return position + offset;
}
```

`if` 세 줄 대신 `offset` 을 둔다. "방향이란 곧 자리 이동량"이 타입에 드러난다.
뷰의 `direction == Direction.RIGHT` 비교는 그대로 쓴다.

### `Line` — 한 줄에서의 이동

```java
public int move(int position) { return directions.get(position).move(position); }
public int size() { return directions.size(); }
```

`size()` 는 `ResultView` 의 `line.directions().size()` 도 정리한다.

### `Ladder` — 끝까지 타기

```java
public int ride(int start)   // 줄마다 move 를 이어 적용한다
```

앞 결과에 의존해 누적하므로 반복문을 쓴다 (규칙 11 단서).

### `Name` — record 로 바꾼다

결과를 이름으로 조회하므로 `equals`/`hashCode` 가 필요하다. compact 생성자에서 지금 검증을
그대로 유지하고 `strip()` 결과를 다시 대입한다. 접근자 이름이 `value()` 라 호출부는 그대로다.

### `Players` — 중복 이름을 거절한다

`pobi,pobi` 면 누구의 결과인지 정의되지 않는다. 1단계에는 없던 제약이지만
**2단계 요구사항(이름으로 조회)이 새로 만들어낸 제약**이다.
`names()` 의 반환 타입을 `List<String>` → `List<Name>` 으로 바꾼다.

### `RandomRungGenerator` — `domain` 밖으로 옮긴다

난수는 인프라다. 도메인은 `BooleanSupplier` 만 알면 된다. 조립하는 `LadderApplication` 옆
(`nextstep.ladder`)으로 옮긴다.

### `InputView` / `ResultView`

- `InputView`: 실행 결과를 읽는다 / 결과를 보고 싶은 사람을 읽는다
- `ResultView`: 상품 줄을 출력한다 / 조회 결과를 출력한다
  상품 줄도 이름 줄과 같은 규칙 — `%5s` 우측 정렬 + 공백 한 칸

## 구현 순서

의존하지 않는 것부터.

1. `Direction.move`
2. `Line.move` / `Line.size`
3. `Ladder.ride`
4. `Prize`
5. `Prizes`
6. `Name` → record, `Players` 중복 거절
7. `GameResult`
8. `RandomRungGenerator` 이동
9. `InputView` / `ResultView` / `LadderApplication`

## 규칙 점검

- **규칙 7 (인스턴스 변수 2개 이하)**: 모든 클래스가 필드 1개다.
- **규칙 5 (패키지 10파일)**: `domain` 은 `Direction` `Height` `Ladder` `Line` `Name`
  `Players` `Prize` `Prizes` `GameResult` 로 **9개**.

## 결정하지 않은 것

- **상품 이름 길이.** 제한하지 않는다. 길면 사다리 열 정렬이 깨지지만 요구사항에 없는
  제약을 발명하지 않는다.

## 요구사항에 없지만 정한 것

- **`all` 을 입력하면 전체를 출력하고 끝낸다.** 그 전까지는 계속 묻는다.
  요구사항에 반복 횟수와 종료 조건이 없다. 실행 예시가 `pobi` → `all` 순으로 끝난다.
  `"all"` 은 `Name` 으로도 유효하므로 `Name` 을 만들기 **전에** 걸러야 한다.
- **없는 이름을 물으면 예외.** 메시지를 출력하고 끝낸다 (1단계와 같은 방식).
- **참여자 수와 실행 결과 수가 다르면 예외.**
- **중복 이름을 거절한다.** 위 `Players` 참고.

## 1단계 리뷰에 대한 답

`Ladder(String names, int height, BooleanSupplier generator)` 부 생성자는 **두지 않는다.**

호출부가 `Players` 를 따로 필요로 하기 때문이다 — `ResultView` 가 이름 줄을 그리고
`GameResult.of()` 가 이름을 쓴다. `Ladder` 가 이름 문자열을 받아 내부에서 `Players` 를
또 만들면 같은 문자열을 두 번 파싱하게 된다. 결국 테스트만 쓰는 생성자가 되어 규칙 13에 걸린다.
