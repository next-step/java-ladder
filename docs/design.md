# Object Graph — 3단계 사다리(인터페이스)

UI 팀과 엔진 팀이 나뉘어 있다는 전제. UI 는 `engine` 패키지의 인터페이스만 보고 개발한다.

## 의존 방향

```
LadderApplication ──▶ LadderGameFactory ──▶ engine.chain.ChainLadderGame
                                        └─▶ engine.rungset.RungSetLadderGame
                  └──▶ controller.LadderController ──▶ engine.LadderGame
                                                   └─▶ view.*

view.*  ──▶ engine.LadderGame            (구현체는 모른다)
engine.chain.*   ──▶ domain.*            (값 객체만 공유)
engine.rungset.* ──▶ domain.*
```

구현체를 아는 곳은 **`LadderGameFactory` 한 곳뿐**이다.

## 계약

```java
public interface LadderGame {
    List<String> names();          // 엔진이 정규화한 참여자 이름
    List<String> prizes();         // 실행 결과(상품)
    boolean[][] rungs();           // [줄][칸] 발판 유무. 칸 수 = 참여자 수 - 1
    Map<String, String> play();    // 이름 → 받은 상품
}
```

**경계에서는 원시값만 주고받는다.** `Name`·`Prize` 포장은 엔진 안에서만 유지한다.
그래서 `engine` 패키지에는 이 인터페이스 파일 하나만 있고, 뷰는 JDK 타입 외에
`LadderGame` 만 안다. 구현체 패키지를 통째로 지워도 뷰·컨트롤러는 컴파일된다.

`rungs()` 가 `boolean[][]` 인 이유: 뷰가 격자를 그리려면 "이 칸에 발판이 있나"만 알면 되고,
그 이상(`Direction` 같은 내부 표현)을 알면 엔진을 갈아끼울 수 없다.

## 두 구현체

| | `engine.chain` | `engine.rungset` |
|---|---|---|
| 내부 표현 | 줄마다 `List<Direction>` (방향 체인) | 줄마다 `Set<Integer>` (발판이 걸린 칸 번호) |
| 겹침 방지 | 오른쪽 다음 칸은 반드시 왼쪽 | 인접한 칸 번호를 넣지 않는다 |
| 이동 | 내 자리의 방향 하나를 읽는다 | 내 칸과 왼쪽 칸에 발판이 있는지 본다 |
| 타입 | `Ladder` `Lines` `Line` `Direction` | `RungLadder` `RungRows` `RungRow` |

둘 다 `domain` 의 `Players` `Prizes` `Name` `Prize` `Height` `GameResult` 를 공유한다.
요구사항의 "내부 자료구조가 달라야 한다"는 사다리 표현을 말하는 것으로 읽었다.

## 계약 테스트

`LadderGameContractTest` 하나가 `@MethodSource` 로 두 엔진을 받아 돌린다.

**난수 소비 순서가 구현마다 다를 수 있으므로 모양이 아니라 성질을 검증한다.**

- 발판이 없으면 모두 자기 자리의 상품을 받는다
- 모든 상품이 정확히 한 번씩 배정된다 (결과가 순열이다)
- 격자는 높이 × (참여자 수 - 1)
- 발판은 서로 붙어 있지 않다
- 이름·상품은 입력 순서를 지킨다
- 참여자 수와 실행 결과 수가 다르면 예외

`RungRow` 의 인접 금지 검사를 지워 돌연변이를 확인했다. rungset 쪽만 두 개가 깨지고
chain 은 멀쩡했다 — 구현체별로 제대로 갈라져 돈다.

## 1·2단계 리뷰 반영

1. **부 생성자** — `Ladder(String names, int height, BooleanSupplier)` 를 두었다.
   1단계 때는 "호출부가 `Players` 를 따로 필요로 해 파싱이 두 번 된다"며 거절했는데,
   그 논리는 `Ladder` 가 참여자를 안 가진다는 전제에서만 성립했다. 지금은 프로덕션이 쓴다.
2. **`ladder.play()`** — `GameResult.of(players, ladder, prizes)` 를 없애고 사다리가 직접 만든다.
   그 결과 `Ladder.ride(int)` 가 비공개가 됐고 `Line.directions()` 도 사라졌다.
   일을 제자리로 옮기니 공개할 것이 줄었다.
3. **`GameResultTest`** — 짝지어진 `Map` 만 넣어 만든다. 사다리 결과를 추측할 일이 없다.
   짝짓기 검증은 `LadderTest` 로 옮겼다.

## 알면서 둔 것

- **`Ladder.play()` 와 `RungLadder.play()` 의 짝짓기 루프가 중복이다.** 엔진 팀이 둘이라는
  전제에서는 자연스럽고, 묶으면 두 구현체가 상속으로 엮인다. 값 객체 공유까지가 선이라고 봤다.
- **상품이 생성자에 묶여 있다.** 같은 사다리로 상품만 바꿔 다시 돌릴 수 없다.
  `play(prizes)` 로 받으면 풀리지만 요구사항에 없어 두었다.
- **`rungset` 에는 구현체별 단위 테스트가 없다.** chain 은 1·2단계에서 TDD 로 쌓은 것이 남아 있다.
  rungset 은 계약 테스트로 덮고 돌연변이로 확인했다.
