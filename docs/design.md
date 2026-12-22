# 객체 그래프

3단계(인터페이스) 설계. PR #2450 리뷰 뒤 바뀐 요구사항에 맞춰 다시 설계했다. 기능과 입출력 형식은 2단계와 같고, 구조만 "팀이 나뉜 상황"에 맞춘다.
- **UI 팀**(controller, view)은 `engine` 인터페이스만 본다.
- **엔진 팀 두 곳**(`line`, `grid`)이 그 인터페이스를 **전부** 각자 구현한다. 이름·실행 결과 검증도 포함이다.
- 두 엔진이 같은 동작을 하는지는 공통 테스트 `LadderEngineTest`가 계약으로 보장한다(Q56).

첫 3단계 설계는 git 기록에 있고, 그때의 결정은 아래 "설계 결정"에 취소선으로 남겼다. 2단계 설계는 맨 아래에 접어 두었다.

## 메시지 찾기
메시지는 "누가 누구에게 무엇을 해 달라고 하는지"이고, 코드에서는 메서드 호출이 된다. 객체보다 메시지를 먼저 찾는다.

### 패키지 경계
| 패키지 | 누구 것 | 클래스 | import 해도 되는 곳 |
|---|---|---|---|
| `engine` | 계약 (모두가 봄) | 인터페이스만: `LadderEngine`, `LadderGame`, `LadderResult`, `BridgeStrategy` | 없음 (JDK만) |
| `line` | 엔진 팀 A | `LineLadderEngine`, `LineLadderGame`, `LineLadderResult` + 2단계 객체 `Participants`, `Names`, `Name`, `Prizes`, `Prize`, `Height`, `LineLadder`, `Line`, `Point`, `Direction`, `PositionRange` | `engine` |
| `grid` | 엔진 팀 B | `GridLadderEngine`, `GridLadderGame`, `GridLadderResult`, `GridLadder`(`boolean[][]`), `Entries`, `Players`, `Player`, `Rewards`, `Reward` | `engine` |
| `controller`, `view` | UI 팀 | `LadderController`, `InputView`, `ResultView` | `engine`만 |
| (루트) | 조립·실행 | `LadderApplication` — 어떤 엔진을 쓸지 정하는 유일한 곳. 엔진을 골라 컨트롤러에 넣고 실행. `RandomBridgeStrategy` (Q60) | `controller`, `engine`, `line` 또는 `grid` 하나 |

- 엔진 교체: `LadderApplication`의 한 줄 `new LineLadderEngine(...)` ↔ `new GridLadderEngine(...)`.
- 엔진 패키지 하나 삭제: Application이 남은 엔진을 쓰고 있으면 프로그램은 그대로 컴파일·실행된다. (공통 테스트의 엔진 목록에서는 그 줄을 빼야 한다)

### Out → In (출력 화면에서 거꾸로)
| 순서 | 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 왜 이 객체인가 |
|---|---|---|---|---|---|
| 1 | `ResultView` | 이름·줄·실행 결과를 줘 | `engine.LadderGame` | `game.toNames()`, `game.toBridges()`, `game.toPrizes()` | view는 engine 타입만 앎. DTO 없이 기본 값으로 그림 (Q47) |
| 2 | `LadderController` | 사다리를 타서 결과를 만들어 | `engine.LadderGame` | `game.play()` → `engine.LadderResult` | |
| 3 | `LadderController` | 이 사람 결과는? / 전체 결과는? | `engine.LadderResult` | `result.prizeOf("pobi")` → `String`, `result.toStrings()` → `Map<String, String>` | 문자열로 묻고 받음. 검증은 엔진이 함 |
| 4-A | `LineLadderGame` | 이름·실행 결과를 짝지어 | `Participants` | `participants.match(lineLadder)` → `LineLadderResult` | 2단계 구조 그대로 (Q40) |
| 4-B | `GridLadderGame` | 시작 칸마다 도착 칸을 구해 | `GridLadder` | `gridLadder.move(start)` → `entries.match(gridLadder)` → `GridLadderResult` | 배열 칸만 보고 내려감 (Q46) |

### In → Out (입력값에서 출발)
| 순서 | 입력 / 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 지키는 규칙 |
|---|---|---|---|---|---|
| 1 | `LadderApplication` | 엔진을 넣어 실행해 | `LadderController` | `new LadderController(new LineLadderEngine(new RandomBridgeStrategy())).run()` | 컨트롤러는 `engine.LadderEngine`으로만 받음 (Q60) |
| 2 | 이름·실행 결과 목록, 높이 | 게임을 한 번에 만들어 | `engine.LadderEngine` | `engine.create(List.of("pobi", "honux"), List.of("꽝", "5000"), 5)` → `engine.LadderGame` | 쉼표로 나누고 앞뒤 공백을 지우는 건 `InputView` (Q61). 실패하면 세 값을 다시 물음 (Q49) |
| 3-A | `LineLadderEngine` | 2단계 객체로 검증하고 사다리를 만들어 | `LineLadderGame` | `new LineLadderGame(names, prizes, 5, strategy)` → 부 생성자가 `Participants`, `Height`, `LineLadder`로 바꿔 주 생성자 `(Participants, LineLadder)`로 넘김 | 2단계 검증 그대로 |
| 3-B | `GridLadderEngine` | 자기 방식으로 검증하고 격자를 만들어 | `GridLadderGame` | `new GridLadderGame(names, prizes, 5, strategy)` → 부 생성자가 `Entries`, `GridLadder(width, 5, strategy)`로 바꿔 주 생성자 `(Entries, GridLadder)`로 넘김 | 같은 규칙을 자체 구현. 같은지는 공통 테스트가 확인 (Q56) |
| 4 | 두 엔진 | 칸마다 가로 라인을 놓을지 물어 | `engine.BridgeStrategy` | `strategy.canDraw()` | 같은 순서로 물음 → 같은 전략이면 같은 사다리 (Q51) |

### 두 방향이 만나는 곳
`engine.LadderGame`. controller는 이 인터페이스에만 메시지를 보내고, 뒤에 어느 엔진 팀의 구현이 있는지 모른다.

### 인터페이스 (`engine`)
| 역할 | 인터페이스 | line 엔진 | grid 엔진 | 테스트에서 |
|---|---|---|---|---|
| 입력 세 값으로 게임을 만든다 | `LadderEngine` | `LineLadderEngine` | `GridLadderEngine` | 두 엔진에 같은 전략을 넣어 `LadderEngineTest` 하나로 검증 |
| 이름·결과·그림을 주고 사다리를 탄다 | `LadderGame` | `LineLadderGame` | `GridLadderGame` | 〃 |
| 이름별 실행 결과 | `LadderResult` | `LineLadderResult` | `GridLadderResult` | 〃 |
| 가로 라인을 놓을지 답한다 | `BridgeStrategy` | 받아서 씀 | 받아서 씀 | `() -> true`, 순서대로 답하는 람다. 실행은 `RandomBridgeStrategy`(루트) |

**하나의 테스트로 두 구현 검증**: `engine` 테스트 패키지의 `LadderEngineTest`가 `@ParameterizedTest` + `@MethodSource`로 두 엔진에 같은 전략을 넣고 아래를 똑같이 검증한다. 이 테스트가 두 팀 사이의 계약이다.
- 이름·실행 결과·줄 모양(`toNames`, `toPrizes`, `toBridges`)
- 요구사항 예시 사다리의 결과(`prizeOf`, `toStrings`)
- 잘못된 입력은 예외: 빈 이름, 6글자 이름, 같은 이름, `all` 이름, 1명, 결과 수 불일치, 높이 0, 참여자가 아닌 이름 조회. 메시지는 비교하지 않는다(Q57)

## 자료 모양 (출력 ↔ 객체)
출력은 2단계와 같다(2단계 설계의 자료 모양 참고). 요구사항 예시(4명, 높이 5)를 엔진마다 다르게 담는다.

```
pobi  honux crong   jk      line: Names(Name 4개)              grid: Players(Player 4개)
    |-----|     |-----|     line: Line(Point 4개)              grid: bridges[0] = {true, false, true}
    |     |-----|     |           Line                                bridges[1] = {false, true, false}
    |-----|     |     |           Line                                bridges[2] = {true, false, false}
    |     |-----|     |           Line                                bridges[3] = {false, true, false}
    |-----|     |-----|           Line                                bridges[4] = {true, false, true}
꽝    5000  꽝    3000          line: Prizes(Prize 4개)            grid: Rewards(Reward 4개)
```

| 객체 | 가진 것 | 이 예시에서 |
|---|---|---|
| `LineLadderGame` | `Participants`(이름·결과 짝), `LineLadder`(`Line` 목록) | 4명, `Line` 5개 × `Point` 4개 |
| `GridLadderGame` | `Entries`(`Players`·`Rewards` 짝), `GridLadder` (Q58) | 4명, 5 × 3 배열 |
| `GridLadder` | `boolean[높이][폭 - 1]`. 칸 `[row][column]`은 `column`과 `column + 1` 기둥 사이의 가로 라인 | 5 × 3 |

## 다이어그램
```mermaid
classDiagram
    namespace engine {
        class LadderEngine {
            <<interface>>
            +create(List~String~ names, List~String~ prizes, int height) LadderGame
        }
        class LadderGame {
            <<interface>>
            +toNames() List~String~
            +toPrizes() List~String~
            +toBridges() List~List~Boolean~~
            +play() LadderResult
        }
        class LadderResult {
            <<interface>>
            +prizeOf(String name) String
            +toStrings() Map~String,String~
        }
        class BridgeStrategy {
            <<interface>>
            +canDraw() boolean
        }
    }
    LineLadderEngine ..|> LadderEngine
    LineLadderEngine --> BridgeStrategy
    LineLadderGame ..|> LadderGame
    LineLadderGame --> Participants
    LineLadderGame --> LineLadder
    LineLadderResult ..|> LadderResult
    Participants --> Names
    Participants --> Prizes
    LineLadder --> Line
    Line --> Point
    Point --> Direction
    GridLadderEngine ..|> LadderEngine
    GridLadderEngine --> BridgeStrategy
    GridLadderGame ..|> LadderGame
    GridLadderGame --> Entries
    Entries --> Players
    Entries --> Rewards
    Players --> Player
    Rewards --> Reward
    GridLadderGame --> GridLadder
    GridLadderResult ..|> LadderResult
    LadderApplication ..> LineLadderEngine : 엔진 고르는 한 줄
    RandomBridgeStrategy ..|> BridgeStrategy
    LadderController --> LadderEngine
    LadderController ..> LadderGame
    LadderController ..> LadderResult
    class LineLadder {
        -List~Line~ lines
    }
    class GridLadder {
        -boolean[][] bridges
    }
    class LineLadderGame {
        -Participants participants
        -LineLadder ladder
    }
```

## 구현 순서
매 단계 기존 테스트가 모두 통과해야 한다. 옮기는 클래스는 테스트도 같이 옮긴다.

1. engine 인터페이스 — `LineStrategy`를 `BridgeStrategy`로 이름을 바꾸고, `LadderEngine`, `LadderGame`, `LadderResult` 인터페이스를 만든다. 지금 engine의 구현 클래스와 domain 클래스는 다음 단계에서 옮긴다 (의존 없음)
2. line 엔진 — engine의 구현(`LineLadder`, `Line`, `Point`, `Direction`, `Height`, `PositionRange`)과 domain 전체를 `line`으로 옮긴다. `LadderGame` → `LineLadderGame`, `LadderResult` → `LineLadderResult`로 이름을 바꿔 engine 인터페이스를 구현하게 하고, `LineLadderEngine`을 만든다. `ArrivalLadder`, `LadderFactory`, `Ladder`와 그 테스트는 지운다 (engine)
3. LadderEngineTest — 공통 계약 테스트를 line 엔진 하나로 먼저 만든다 (line)
4. grid 엔진 — `GridLadder`(`boolean[][]`), `Players`, `Rewards`, `Entries`, `GridLadderResult`, `GridLadderGame`, `GridLadderEngine`. 끝나면 `LadderEngineTest`의 엔진 목록에 더한다 (engine)
5. factory — `RandomBridgeStrategy`, `LadderEngineFactory`(엔진 고르는 한 줄) (line 또는 grid)
6. UI — `controller.LadderController(LadderEngine)`, view가 engine 타입만 받게 바꾸고 `dto` 패키지 삭제. `LadderApplication`은 조립만 (실행 확인)
7. 리뷰 재점검 — `factory`를 지우고 `LadderApplication`이 엔진을 고른다(Q60). 계약은 `List<String>`을 받고 쉼표 나누기는 `InputView`로 옮긴다(Q61)

## 설계 결정
입력·출력 규칙은 `docs/requirement.md`의 "직접 정한 요구사항"에 있고, 여기서는 "(requirement)"로만 가리킨다. 바뀐 결정은 취소선과 `→ Qn`으로 남긴다.

| Q | 질문 | 결정 |
|---|---|---|
| Q1 | 이름 앞뒤 공백? | 제거 후 검증 (requirement) |
| Q2 | 최소 인원? | 2명 (requirement) |
| Q3 | 같은 이름? | 예외 (requirement) |
| Q4 | 이름 정렬? | 6칸 오른쪽 정렬 (requirement) → 첫 이름은 Q19 |
| Q5 | 높이 0 이하? | 예외, 최소 1 (requirement) |
| Q6 | View에 넘길 자료? | ~~`LadderGame`이 DTO `LadderShape`(record) 하나로 넘김~~ → Q29 |
| Q7 | 칸 표현? | ~~`Boolean` 그대로~~ → Q13 |
| Q8 | 이름·사다리를 묶는 루트 객체? | `LadderGame`. Application은 이것에만 메시지를 보냄 |
| Q9 | Ladder가 쓸 높이 수? | `Height.count()` |
| Q10 | `LineGenerator`가 -er 규칙에 걸림 | `LineStrategy`, 실행용 `RandomLineStrategy` |
| Q11 | 폭이 안 맞는 사다리·게임? | 막음. `Ladder`는 빈 사다리·줄마다 다른 폭, `LadderGame`은 이름 수 ≠ 폭을 예외 |
| Q12 | 기둥 1개 이하인 줄? | 막음. 사다리 쪽 파라미터는 `width`(기둥 수)로 부름 |
| Q13 | `Boolean` 포장? | 기둥 단위 `Point(left, right)`. `Line`은 `List<Point>` 일급 컬렉션. 2단계 `move()` 자리 |
| Q14 | `toPoints()`가 `Boolean`을 돌려줌 | `toBridges()` |
| Q15 | `Line(List<Point>)`와 `Line(List<Boolean>)` 타입 소거 충돌 | 테스트용 부 생성자를 `Line(Boolean... bridges)`로 |
| Q16 | `List<List<Boolean>>`가 읽기 어려움 | 출력용 record `LineShape(bridges)`로 감쌈. DTO에 `Point`는 넣지 않음 |
| Q17 | "앞 기둥 오른쪽 = 다음 기둥 왼쪽"은 누가? | `Point.next(lineStrategy)`, `last()`. `Line`은 첫 기둥만 만듦 |
| Q18 | 그림 자료 이름이 2단계 "실행 결과"와 겹침 | `LadderResult`·`LineResult`·`result()` → `LadderShape`·`LineShape`·`shape()` |
| Q19 | 6칸 정렬이면 이름 끝이 기둥보다 한 칸 오른쪽 | 줄 앞 4칸 유지, 첫 이름만 5칸 (requirement) |
| Q20 | 결과 조회는 언제 끝나나? | `all`까지 반복, `all` 결과를 출력하고 끝냄 (requirement) |
| Q21 | 참여자 이름이 `all`이면? | 예외. 조회 명령과 구분할 수 없음 (requirement) |
| Q22 | 실행 결과 하나의 규칙? | 이름과 같음. 공백 제거, 빈 값 금지, 1~5글자 (requirement) |
| Q23 | 실행 결과 줄 정렬? | 이름 줄과 같음. 첫 칸 5칸, 나머지 6칸 오른쪽 정렬 (requirement) |
| Q24 | `LadderGame`은 필드 2개가 한계인데 실행 결과는 어디에? | 이름과 실행 결과를 짝으로 묶는 `Participants(names, prizes)`. 개수 검증은 여기서 한 번. `LadderGame(participants, ladder)`, `shape()`, `play()`는 인자 없음 |
| Q25 | 참여자가 아닌 이름으로 조회하면? | `[ERROR] 메시지` 출력 후 다시 물음 (requirement) |
| Q26 | 위치를 `Position`으로 포장할까? | `int` 그대로. 0 이상 폭 미만 검증은 폭을 아는 `Line.move`가 함 |
| Q27 | 테스트에서 `new LadderGame(new Names(...), new Height(2), …)`가 길다 (PR #2444 리뷰) | 원시값 부 생성자 `LadderGame(String names, int height, LineStrategy)`를 두고, 2단계에서 `String prizes`를 더함. 2단계 기능 전에 먼저 반영 |
| Q29 | domain이 dto를 import함 (PR #2446 리뷰) | 의존 방향을 dto → domain으로. 도메인은 `toNames()`·`toPrizes()`·`toBridges()`·`prizeOf()`·`toMap()`처럼 기본 값·도메인 값만 주고, DTO가 도메인 객체를 받는 부 생성자(`new LadderShape(ladderGame)`, `new PlayerResult(name, prize)`)로 만든다. 전체 결과 목록은 Application이 `toMap()`으로 만든다. Q6 대체 |
| Q30 | `Point.move()`의 if문 (PR #2446 리뷰) | `Direction` enum(LEFT -1, RIGHT +1, DOWN 0). `Point`는 `boolean left, right` 대신 `Direction` 하나를 들고, 이동은 `direction.move(position)`. 양쪽 라인 금지 검증은 `Direction.of(left, right)`가 함. `Point(boolean, boolean)`은 부 생성자로 남김 |
| Q28 | `LadderShape(names, lines, prizes)`는 필드 3개 (규칙 7) | 이름·실행 결과를 `ParticipantsShape(names, prizes)`로 묶어 `LadderShape(participants, lines)`. 도메인의 `Participants` 짝과 같은 모양 |
| Q31 | 엔진 인터페이스에 둘 메시지? | `move(start)`, `width()`, `toBridges()` 전부. `LadderGame`이 지금 사다리에 묻는 그대로. 구현이 바뀌어도 그림까지 같게 나옴 |
| Q32 | 두 번째 구현? | ~~도착 위치를 만들 때 한 번 계산해 두고, `move`는 꺼내기만 하는 구현~~ → Q46 |
| Q33 | 엔진 구현은 누가 고르고 만드나? | ~~`LadderFactory.create(width, height)`~~ → Q39. 만드는 인터페이스를 주입. `LadderGame`이 폭(참여자 수)으로 만들고, 어떤 구현인지는 Application이 람다로 넣음(`LineStrategy`와 같은 방식) |
| Q34 | `Height`, `LineStrategy`는 어느 패키지? | ~~둘 다 `engine`~~ → Q50 |
| Q35 | 이름? | ~~인터페이스 `Ladder`, 구현 1 `LineLadder`(줄을 따라 내려감, 기존 `Ladder` 이름을 바꿈), 구현 2 `ArrivalLadder`(도착 위치를 가진 사다리), 만드는 인터페이스 `LadderFactory`. 공통 테스트는 `LadderTest`, 기존 `LadderTest`는 `LineLadderTest`로~~ → Q46 |
| Q36 | `ArrivalLadder`의 구조? | `LineLadder`를 감싸고(그림·폭·검증은 맡김) 시작 위치별 도착 위치 목록만 더 가짐. 필드 2개 → Q43 |
| Q37 | 공통 테스트가 검증할 범위? | `width`, `move`, `toBridges`만 `LadderTest`에서 두 구현으로 검증. 생성 검증(빈 사다리, 줄마다 폭 다름)은 `LineLadderTest`에 둠 |
| Q38 | 실행(Application)에서 쓸 구현? | ~~`ArrivalLadder`~~ → Q48 |
| Q39 | `LadderGame`이 `new LineLadder(...)`(원시값 부 생성자)와 `Height`에 의존 → "엔진 바깥은 인터페이스에만 의존" 위반 | ~~`LadderFactory.create(int width)`. 높이·전략·구현은 Application이 람다로 넣음. `LadderGame`은 `Ladder`, `LadderFactory`만 앎. 원시값 부 생성자는 `(String names, String prizes, LadderFactory)`로 바꿈(Q27 유지)~~ → Q48 |
| Q40 | 코드 점검: `LadderGame.play()`가 `participants.size()`, `nameAt()`, `prizeAt()`으로 꺼내서 짝을 지음 (Tell, Don't Ask) | 이름·실행 결과를 가진 `Participants`가 `match(Ladder)`로 `LadderResult`를 만듦. `Participants`는 engine 인터페이스 `Ladder`만 앎(Q39 범위 안). `play()`는 `participants.match(ladder)`. `Participants.nameAt`, `prizeAt`은 없앰 |
| Q41 | 코드 점검: `LadderResult.toMap()`이 내부 `Map<Name, Prize>`를 그대로 내보냄 (getter) | `toStrings()`가 `Map<String, String>`(참여자 순서)으로 바꿔 줌. 다른 도메인의 `toStrings()`, `toNames()`와 같은 모양. 한 사람 조회 `prizeOf(Name)`은 그대로 |
| Q42 | 코드 점검: `ArrivalLadder`에 `equals/hashCode`가 없고, 위치 범위 검증 코드·메시지가 `Line`과 중복 | `ArrivalLadder`도 감싼 `LineLadder`로 `equals/hashCode`. 범위 검증은 engine 안의 package-private 클래스 하나로 모아 둘이 같이 씀 |
| Q43 | `ArrivalLadder`가 만든 뒤에도 `LineLadder`를 통째로 들고 있음. `move`에는 안 쓰고 `width`, `toBridges`에만 씀 | ~~만들 때만 `LineLadder`로 검증·계산하고, 도착 위치 목록(`arrivals`)과 가로 라인 여부(`bridges`)만 가짐. 두 구현의 차이가 "줄을 가진 사다리" ↔ "결과와 그림만 가진 사다리"로 분명해짐. Q36 대체. `bridges`를 record로 포장하는 건 2단계 리뷰에서 미룬 Bridges 건과 함께 다룸~~ → Q46 |
| Q44 | `ArrivalLadder`가 특정 구현 `LineLadder`를 앎 (엔진 안이라 규칙 위반은 아니지만 결합) | ~~생성자가 인터페이스 `Ladder`를 받음. 어떤 구현이든 도착 위치를 미리 계산해 두는 데코레이터. `(width, height, strategy)`, `(List<Line>)` 부 생성자는 없애고 조립은 Application(`width -> new ArrivalLadder(new LineLadder(width, height, new RandomLineStrategy()))`)과 테스트가 함~~ → Q46 |
| Q45 | 이름·결과 짝짓기와 검증(게임 로직)은 어디에? controller·view는 engine 타입만 알아야 함 | ~~engine에 `LadderGame`·`LadderResult` 인터페이스를 두고 domain(`Game`·`GameResult`)이 구현. domain은 `engine.Ladder`로 위치를 계산하고, 두 엔진이 같은 이름 검증을 공유~~ → Q54 |
| Q46 | 두 번째 엔진? (내부 자료구조가 달라야 함. `ArrivalLadder`는 다른 `Ladder`를 감싸 혼자 만들어지지 못함) | `grid.GridLadder`: `boolean[높이][폭 - 1]` 격자. `ArrivalLadder`는 지움. Q32·Q35·Q43·Q44 대체 |
| Q47 | view가 engine 타입만 알아야 하는데 dto는? | `dto` 패키지 삭제. view는 `engine.LadderGame`·`engine.LadderResult`가 주는 기본 값(`List<String>`, `List<List<Boolean>>`, `Map<String, String>`, `String`)으로 그림. Q16·Q28·Q29의 DTO 부분 대체 |
| Q48 | 엔진을 고르는 팩토리 위치? | ~~`factory.LadderGameFactory`(`engine.LadderGameCreator` 구현) 한 곳만 엔진 구현을 import. 교체는 한 줄. `LadderApplication.main`은 팩토리를 컨트롤러에 넣기만 함. Q38·Q39 대체~~ → Q55 |
| Q49 | controller가 `Names`·`Height`를 못 만들면 입력 재시도는? | 이름·실행 결과·높이를 다 받고 `creator.create(...)`로 한 번에 만듦. 실패하면 세 값을 모두 다시 물음 (requirement) |
| Q50 | `Height`, `LineStrategy`는 어디로? (engine에는 인터페이스만) | ~~`Height`는 `domain`(입력 검증). `LineStrategy`는 `engine.BridgeStrategy`로 이름을 바꿈(두 엔진이 같이 씀). 랜덤 구현은 `factory.RandomBridgeStrategy`. Q34 대체~~ → Q54 |
| Q51 | 공통 테스트에서 두 엔진이 같은 사다리를 만들려면? | ~~두 Creator가 위 행부터, 왼쪽 칸부터 `canDraw()`를 묻고, 왼쪽 칸에 라인이 있으면 묻지 않고 비움. 같은 전략이면 같은 사다리. 생성 검증(빈 사다리, 줄 폭)은 각 엔진 테스트에 둠(Q37 유지)~~ → Q56 |
| Q52 | domain 클래스 이름이 engine 인터페이스(`LadderGame`, `LadderResult`)와 겹침 | ~~domain 쪽을 `Game`, `GameResult`로 바꿈. 테스트·사용처가 FQN 없이 씀~~ → Q54 |
| Q53 | controller는? | ~~`controller.LadderController(LadderGameCreator)`가 입출력 흐름을 맡음. `all` 명령 비교는 controller 상수. `Name`의 `all` 이름 금지 검증은 그대로~~ → Q55 |
| Q54 | 엔진 팀이 engine 인터페이스를 전부 구현하게 할까? (Q45 설계는 `LadderGame` 등을 domain·factory가 구현해 "엔진 팀 두 곳이 구현체를 만든다"는 이야기와 어긋남) | 그렇게 함. engine은 `LadderEngine`, `LadderGame`, `LadderResult`, `BridgeStrategy` 4개. 2단계 domain·`Height`는 `line` 엔진 내부로, `grid` 엔진은 이름·결과 검증을 자체 구현. 공통 domain 층은 두지 않음. Q45·Q50·Q52 대체 |
| Q55 | 팩토리·컨트롤러 이름과 모양? | ~~`factory.LadderEngineFactory`의 `engine()`이 `engine.LadderEngine`을 돌려줌(엔진 고르는 한 줄).~~ → Q60. `controller.LadderController(LadderEngine)`. `all` 명령 비교는 controller 상수. Q48·Q53 대체 |
| Q56 | 두 엔진의 이름 규칙이 중복되는데 같은 동작은 어떻게 보장? | `LadderEngineTest`(`@ParameterizedTest`)가 사다리 결과와 입력 규칙(빈 이름, 길이, 중복, `all`, 인원, 결과 수, 높이, 없는 이름 조회)을 두 엔진에 똑같이 검증. 두 엔진은 위 행·왼쪽 칸부터 `canDraw()`를 묻고, 왼쪽 칸에 라인이 있으면 묻지 않음. Q51 대체 |
| Q57 | 공통 테스트가 예외 메시지까지 같게 볼까? | 예외가 나는지만 봄. 메시지는 엔진마다 달라도 됨. 각 엔진의 단위 테스트는 메시지까지 봐도 됨 |
| Q58 | `GridLadderGame`이 `Players`, `Rewards`, `GridLadder` 3개를 가지면 인스턴스 변수 2개 규칙에 걸림 | `Entries(players, rewards)`로 묶어 `GridLadderGame(entries, gridLadder)`. 개수 검증과 짝짓기는 `Entries`가 함 (line의 `Participants`와 같은 역할) |
| Q59 | `LadderGame.toBridges()`의 `List<List<Boolean>>`를 계약에서 감쌀까? (engine엔 인터페이스만 둘 수 있어 값 객체는 못 둠) | 감싸지 않음. 두 팀 사이 계약을 JDK 타입으로 작게 유지. 감싸려면 `LadderRow` 인터페이스가 필요해 두 팀이 행 객체를 하나씩 더 구현해야 함 |
| Q60 | 팩토리 클래스를 따로 둘까? (리뷰 코멘트의 그림은 `Application ← 어떤 구현체를 쓸지 결정하는 유일한 곳(조립/팩토리)`) | 두지 않음. `LadderApplication`이 엔진을 고르는 유일한 곳. `factory` 패키지·`LadderEngineFactory` 삭제. `RandomBridgeStrategy`는 조립에만 쓰여 Application 옆(루트)에 둠. Q55의 팩토리 부분을 대체 |
| Q61 | 계약이 `"pobi,honux"` 같은 쉼표 문자열을 받으면 두 엔진이 각자 나눔. 쉼표는 입력 형식 | `create(List<String> names, List<String> prizes, int height)`. 쉼표로 나누고(끝의 빈 값 유지) 앞뒤 공백을 지우는 건 `InputView`. 엔진은 목록의 값만 검증 |
| Q62 | grid는 이름·실행 결과를 `String`으로 들고 있어 원시값 포장 규칙에 걸리고, line과 클래스 수 차이가 자료구조가 아닌 포장 여부에서 생김 | grid에 `Player`, `Reward` 값 객체를 둠. 검증(빈 값, 5글자, `all`)은 값 객체가 맡고 `Players`, `Rewards`는 개수·중복만 봄. 두 엔진의 차이는 사다리 자료구조만 남김 |

## 열린 질문
- 없음

## 2단계 설계 (완료)
<details>
<summary>2단계 - 사다리(게임 실행) 메시지 찾기·자료 모양·구현 순서 펼치기</summary>

2단계(게임 실행) 설계. 1단계에서 만든 객체(`Name`, `Names`, `Height`, `Point`, `Line`, `Ladder`, `LadderGame`, `LadderShape`)는 그대로 두고, 사다리를 타는 메시지(`move`), 이름과 실행 결과를 짝으로 묶는 `Participants`, 실행 결과 객체를 더한다. **굵게** 쓴 것이 2단계에서 새로 생기거나 바뀌는 것이다.

### 메시지 찾기
메시지는 "누가 누구에게 무엇을 해 달라고 하는지"이고, 코드에서는 메서드 호출이 된다. 객체보다 메시지를 먼저 찾는다.

#### Out → In (출력 화면에서 거꾸로)
화면이 둘이다. "사다리 결과"(사다리 그림 + 실행 결과 줄)와 "실행 결과"(이름별 결과).

**화면 1. 사다리 결과** → 1단계 `LadderShape`에 실행 결과 줄이 더해진다.

| 순서 | 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 왜 이 객체인가 |
|---|---|---|---|---|---|
| 1 | Application → ResultView | 사다리를 그려 줘 | `ResultView` | `ResultView.viewLadder(shape)` | View는 DTO만 안다 |
| 2 | Application | 그릴 자료를 만들어 | dto `LadderShape` | **`new LadderShape(ladderGame)`** → `ladderGame.toNames()`, `toPrizes()`, `toBridges()` | domain은 dto를 모른다. dto가 domain에 묻는다(Q29) |
| 3 | `LadderGame` | 이름·실행 결과를 기본 값으로 줘 | **`Participants`** | **`participants.toNames()`**, **`toPrizes()`** | 이름과 실행 결과를 짝으로 가진 객체(Q24). DTO는 `ParticipantsShape`로 같은 짝(Q28) |
| 3-1 | `Participants` | 문자열로 바꿔 줘 | `Names`, **`Prizes`** | `names.toStrings()`, **`prizes.toStrings()`** | 게터 대신 스스로 바꿔서 줌 |
| 4 | `LadderGame` | 줄들을 가로 라인 여부로 바꿔 줘 | `Ladder` | `ladder.toBridges()` | 1단계와 같음 |

**화면 2. 실행 결과** → 사다리를 타는 메시지와 결과 객체가 나온다.

| 순서 | 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 왜 이 객체인가 |
|---|---|---|---|---|---|
| 1 | Application → ResultView | 이 사람의 결과 / 전체 결과를 보여 줘 | `ResultView` | **`ResultView.viewResult(playerResult)`**, **`viewResults(playerResults)`** | View는 DTO만 안다 |
| 2 | Application | 이 이름의 결과를 줘 / 전체를 줘 | **`LadderResult`** | **`ladderResult.prizeOf(name)`** → `new PlayerResult(name, prize)`, **`ladderResult.toMap()`** → Application이 `PlayerResult` 목록으로 바꿈 | 이름 → 실행 결과를 모두 가진 객체. domain은 DTO를 만들지 않는다(Q29) |
| 3 | Application | 사다리를 타서 결과를 만들어 | `LadderGame` | **`ladderGame.play()`** → `LadderResult` | 참여자와 사다리를 둘 다 가진 객체 |
| 4 | `LadderGame` | 이 시작 위치에서 타면 어디로 가? | `Ladder` | **`ladder.move(start)`** → 도착 위치 | 줄을 모두 가진 객체. 줄마다 위치를 넘김 |
| 5 | `Ladder` | 이 위치에서 한 줄 내려가면 어디? | `Line` | **`line.move(position)`** | 기둥 목록은 Line만 가짐 |
| 6 | `Line` | 이 기둥에서 어디로 가? | `Point` | **`point.move(position)`** | 왼쪽 라인이면 -1, 오른쪽 라인이면 +1, 없으면 그대로(Q13·Q17에서 둔 자리) |
| 7 | `LadderGame` | 시작 위치의 이름 / 도착 위치의 실행 결과를 줘 | **`Participants`** | **`participants.nameAt(start)`**, **`prizeAt(end)`** | 짝을 가진 객체에게 물음 |
| 7-1 | `Participants` | 그 위치의 값을 줘 | `Names`, **`Prizes`** | **`names.nameAt(start)`**, **`prizes.prizeAt(end)`** | 순서는 목록만 앎 |

#### In → Out (입력값에서 출발)
입력값이 어떤 객체를 거쳐 결과가 되는지 따라간다. 1단계의 이름·높이·사다리 생성(Name, Names, Height, Ladder, Line, Point)은 그대로다.

| 순서 | 입력 / 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 지키는 규칙 |
|---|---|---|---|---|---|
| 1 | `"pobi,honux,crong,jk"` | 이름 목록을 만들어 | `Names` | `new Names(...)` | 1단계와 같음. **`all`은 이름으로 못 씀(Q21)** |
| 2 | `"꽝,5000,꽝,3000"` | 실행 결과 목록을 만들어 | **`Prizes`** | **`new Prizes("꽝,5000,꽝,3000")`** | 쉼표 분리, 빈 값 금지 |
| 3 | `Prizes` | 실행 결과 하나를 만들어 | **`Prize`** | **`new Prize("꽝")`** | 공백 제거, 빈 값 금지, 1~5글자(Q22) |
| 3-1 | Application | 이름과 실행 결과를 짝지어 | **`Participants`** | **`new Participants(names, prizes)`** | **개수가 같아야 함(Q24)**. 다르면 실행 결과만 다시 입력 |
| 4 | `"5"` | 높이를 만들어 | `Height` | `new Height(5)` | 1단계와 같음 |
| 5 | Application | 사다리 게임을 만들어 | `LadderGame` | **`new LadderGame(participants, height, lineStrategy)`** | 폭 = 참여자 수 |
| 5-1 | 테스트 | 원시값으로 게임을 만들어 | `LadderGame` | **`new LadderGame("pobi,jk", "꽝,5000", 2, lineStrategy)`** | 부 생성자. 변환만 하고 주 생성자로 넘김(Q27) |
| 6 | `"pobi"` | 이 이름의 결과를 찾아 | **`LadderResult`** | **`ladderResult.prizeOf(new Name("pobi"))`** | 참여자가 아니면 예외 → 다시 입력(Q25) |
| 7 | `"all"` | 전체 결과를 줘 | **`LadderResult`** | **`ladderResult.toMap()`** | `all`이면 조회를 끝냄(Q20) |

#### 두 방향이 만나는 곳
`LadderGame`. 참여자(`Participants`)와 사다리를 묶고 있어서, 화면 1의 그림 자료와 화면 2의 결과(`LadderResult`)를 모두 여기서 만든다. 인스턴스 변수 2개 규칙 때문에 이름과 실행 결과는 `Participants` 하나로 묶어 들고 있다(Q24).

#### 인터페이스 (DIP)
| 역할 | 인터페이스 | 실행에서 | 테스트에서 |
|---|---|---|---|
| 가로 라인을 놓을지 답한다 | `LineStrategy` | `RandomLineStrategy` (Application이 넣어 줌) | `() -> true`, `() -> false` 람다 |

2단계에서 새 인터페이스는 없다. 사다리 타기는 정해진 규칙이라 바뀔 구현이 없다.

### 자료 모양 (출력 ↔ 객체)
요구사항 실행 결과(4명, 높이 5)가 객체에 어떻게 담기는지 보여 준다.

```
pobi  honux crong   jk                                      ← Names (위치 0, 1, 2, 3)
    |-----|     |-----|     Line 1 → [true,  false, true ]
    |     |-----|     |     Line 2 → [false, true,  false]
    |-----|     |     |     Line 3 → [true,  false, false]
    |     |-----|     |     Line 4 → [false, true,  false]
    |-----|     |-----|     Line 5 → [true,  false, true ]
꽝    5000  꽝    3000                                      ← Prizes (위치 0, 1, 2, 3)
```

| 객체 | 가진 것 | 이 예시에서 |
|---|---|---|
| `Names` | 참여자 `Name` 목록 | 4개 (pobi, honux, crong, jk) |
| **`Prizes`** | 실행 결과 `Prize` 목록 (아래 기둥 순서) | 4개 (꽝, 5000, 꽝, 3000) |
| **`Participants`** | `Names`와 `Prizes` 한 쌍 (개수가 같음) | 4쌍 |
| `Ladder` | 높이만큼의 `Line` 목록 | 5개 |
| `Line` | 기둥마다 `Point` 목록 | 각 4개 (폭) |
| **`LadderResult`** | 이름 → 실행 결과 (`Map<Name, Prize>`, 이름 순서 유지) | pobi→꽝, honux→3000, crong→꽝, jk→5000 |

**사다리 타기 (`ladder.move(start)`)**: 줄마다 `line.move(position)`, 그 안에서 그 위치 기둥의 `point.move(position)`.

| 시작 | Line 1 | Line 2 | Line 3 | Line 4 | Line 5 | 도착 | 실행 결과 |
|---|---|---|---|---|---|---|---|
| pobi 0 | → 1 | → 2 | 2 | → 1 | → 0 | 0 | 꽝 |
| honux 1 | → 0 | 0 | → 1 | → 2 | → 3 | 3 | 3000 |
| crong 2 | → 3 | 3 | 3 | 3 | → 2 | 2 | 꽝 |
| jk 3 | → 2 | → 1 | → 0 | 0 | → 1 | 1 | 5000 |

- 요구사항 예시의 "all" 출력과 같다.
- 기둥 하나는 왼쪽·오른쪽 라인이 동시에 있을 수 없으므로(Q13) `point.move`는 갈 곳이 하나로 정해진다.
- 시작 위치마다 도착 위치가 달라서(가로 라인이 위치를 맞바꿈) 실행 결과가 겹치지 않고 하나씩 대응한다.

### 구현 순서
1단계 객체(Name, Names, Height, Point, Line, Ladder, LadderGame, UI)는 만들어져 있다. 2단계는 아래 순서로 더한다.

0. LadderGame (1단계 리뷰 반영) — 기능을 더하기 전에 `LadderGame(String names, int height, LineStrategy)` 부 생성자를 두고 기존 테스트를 원시값 생성으로 바꾼다 (Q27)
1. Point — `move(position)`: 왼쪽 라인이면 -1, 오른쪽 라인이면 +1, 없으면 그대로 (의존 없음)
2. Line — `move(position)`: 그 위치 기둥에게 묻는다. 폭 밖 위치는 예외 (Point)
3. Ladder — `move(start)`: 줄마다 위에서 아래로 위치를 넘긴다 (Line)
4. Prize — 실행 결과 하나. 공백 제거, 빈 값 금지, 1~5글자 (의존 없음)
5. Prizes — 쉼표로 구분한 실행 결과 목록, 일급 컬렉션. 위치로 꺼내기, 문자열 목록으로 바꾸기 (Prize)
6. Names — `nameAt(position)`, 이름 `all` 금지 (Name)
7. Participants — 이름과 실행 결과 한 쌍. 개수가 같아야 함. 위치로 이름·실행 결과 꺼내기, 출력 자료 `ParticipantsShape`로 바꾸기 (Names, Prizes)
8. LadderResult — 이름 → 실행 결과. 이름 하나·전체를 `PlayerResult`(record)로 바꿈. 참여자가 아니면 예외 (Name, Prize)
9. LadderGame — 필드를 `Names`에서 `Participants`로 바꾼다. 원시값 부 생성자는 `(String names, String prizes, int height, LineStrategy)`가 된다. `play()`로 `LadderResult`를 만들고, `shape()`에 실행 결과 줄을 담는다. 참여자 수 ≠ 폭이면 예외 (Participants, Ladder)
   - LadderShape의 이름 목록을 `ParticipantsShape(names, prizes)`로 바꿈(Q28), PlayerResult(record) 추가 — `nextstep.ladder.dto`
10. UI / Application — 실행 결과 입력, "사다리 결과" 출력(실행 결과 줄 포함), 결과 조회 반복

</details>
