# 객체 그래프

## 메시지 찾기
메시지는 "누가 누구에게 무엇을 해 달라고 하는지"이고, 코드에서는 메서드 호출이 된다. 객체보다 메시지를 먼저 찾는다.

### Out → In (출력 화면에서 거꾸로)
화면을 그리려면 누가 무엇을 줘야 하는지 거슬러 올라간다. → 출력에 꼭 필요한 객체(`LadderGame`, `LadderShape`, `LineShape`)가 나온다.

| 순서 | 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 왜 이 객체인가 |
|---|---|---|---|---|---|
| 1 | Application → ResultView | 이 자료로 화면을 그려 줘 | `ResultView` | `ResultView.viewLadder(shape)` | View는 DTO만 안다 |
| 2 | Application | 그릴 자료를 줘 | `LadderGame` | `ladderGame.shape()` → `LadderShape` | 이름과 사다리를 둘 다 가진 유일한 객체 |
| 3 | `LadderGame` | 이름들을 문자열로 바꿔 줘 | `Names` | `names.toStrings()` | 게터 대신 스스로 바꿔서 줌(디미터) |
| 4 | `LadderGame` | 줄 하나를 출력 자료로 담아 줘 | `LineShape` | `new LineShape(bridges)` | 줄마다 감싸 `List<List<Boolean>>`를 읽기 쉽게 함(Q16). `Ladder`는 DTO를 모름 |
| 5 | `LadderGame` | 줄들을 가로 라인 여부로 바꿔 줘 | `Ladder` | `ladder.toBridges()` | 3번과 같음 |
| 6 | `Ladder` | 이 줄의 가로 라인 여부를 줘 | `Line` | `line.toBridges()` | 기둥 목록은 Line만 가짐. 기둥마다 오른쪽 라인 여부를 모으고 마지막 기둥은 뺀다 |
| 7 | `Line` | 오른쪽에 가로 라인이 있니? | `Point` | `point.hasRight()` | 라인 정보는 기둥이 가짐 |

### In → Out (입력값에서 출발)
입력값이 어떤 객체를 거쳐 사다리가 되는지 따라간다. → 검증·조립 책임을 가진 객체(`Name`, `Names`, `Height`, `Point`, `Line`)가 나온다.

| 순서 | 입력 / 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 지키는 규칙 |
|---|---|---|---|---|---|
| 1 | `"pobi,honux,crong,jk"` | 이름 목록을 만들어 | `Names` | `new Names("pobi,honux,crong,jk")` | 쉼표 분리, 공백 제거, 2명 이상, 중복 없음 |
| 2 | `Names` | 이름 하나를 만들어 | `Name` | `new Name("pobi")` | 1~5글자 |
| 3 | `"5"` | 높이를 만들어 | `Height` | `new Height(5)` | 1 이상 |
| 4 | Application | 사다리 게임을 만들어 | `LadderGame` | `new LadderGame(names, height, lineStrategy)` | — |
| 5 | `LadderGame` | 참여자 수 × 높이 사다리를 만들어 | `Ladder` | `new Ladder(names.size(), height, lineStrategy)` | 높이만큼 줄 |
| 6 | `Ladder` | 한 줄 만들어 | `Line` | `new Line(4, lineStrategy)` | 기둥 수 = 폭, 2개 이상. 첫 기둥은 왼쪽, 마지막 기둥은 오른쪽 라인 없음. 이웃 기둥끼리 맞물림 |
| 7 | `Line` | 첫 기둥 만들어 | `Point` | `new Point(false, lineStrategy.canDraw())` | 첫 기둥은 왼쪽 라인 없음. 왼쪽·오른쪽 라인이 동시에 있으면 안 됨 |
| 8 | `Line` | 다음 기둥 만들어 | `Point` | `previous.next(lineStrategy)` | 내 오른쪽 라인이 다음 기둥의 왼쪽 라인이 됨 |
| 9 | `Point` | 오른쪽에 가로 라인을 놓을까? | `LineStrategy` | `lineStrategy.canDraw()` | 내 오른쪽에 라인이 있으면 묻지 않고 비움 |
| 10 | `Line` | 마지막 기둥 만들어 | `Point` | `previous.last()` | 마지막 기둥은 오른쪽 라인 없음 |
| 11 | `Line` | (검증) 다음 기둥과 맞물리니? | `Point` | `point.matchesNext(next)` | 기둥 목록을 직접 받을 때(`new Line(points)`) 내 오른쪽 라인 여부 = 다음 기둥 왼쪽 라인 여부 |

### 두 방향이 만나는 곳
`LadderGame`. 입력 쪽에서는 사다리를 조립하는 시작점이고, 출력 쪽에서는 그릴 자료를 내주는 끝점이다. Application은 이 객체 하나에만 메시지를 보낸다.

### 인터페이스 (DIP)
| 역할 | 인터페이스 | 실행에서 | 테스트에서 |
|---|---|---|---|
| 가로 라인을 놓을지 답한다 | `LineStrategy` | `RandomLineStrategy` (Application이 넣어 줌) | `() -> true`, `() -> false` 람다 |

도메인(`Point`, `Line`, `Ladder`, `LadderGame`)은 인터페이스만 알고 `RandomLineStrategy`는 모른다.

## 자료 모양 (출력 ↔ 객체)
요구사항 실행 결과(4명, 높이 5)가 객체에 어떻게 담기는지 보여 준다.

```
pobi  honux crong   jk
    |-----|     |-----|     Line 1 → [true,  false, true ]   ← 출력 자료 LineShape.bridges (칸마다)
    |     |-----|     |     Line 2 → [false, true,  false]
    |-----|     |     |     Line 3 → [true,  false, false]
    |     |-----|     |     Line 4 → [false, true,  false]
    |-----|     |-----|     Line 5 → [true,  false, true ]
```

| 객체 | 가진 것 | 이 예시에서 |
|---|---|---|
| `Names` | 참여자 `Name` 목록 | 4개 (pobi, honux, crong, jk) |
| `Ladder` | 높이만큼의 `Line` 목록 | 5개 (`Height.count()`) |
| `Line` | 기둥마다 `Point` 목록 | 각 4개 (폭) |
| `Point` | 왼쪽·오른쪽 가로 라인 여부 | Line 1 → `P(F,T) P(T,F) P(F,T) P(T,F)` |

- 한 `Point`에 왼쪽·오른쪽 라인이 동시에 있을 수 없다(`|-----|-----|`의 가운데 기둥). 어느 쪽으로 갈지 정할 수 없기 때문이다.
- 다리 하나는 앞 기둥의 오른쪽과 뒤 기둥의 왼쪽에 두 번 기록된다. 그래서 `Line`이 이웃 기둥끼리 맞물리는지 검증한다.
- `line.toBridges()`는 기둥마다 오른쪽 라인 여부를 모으고 마지막 기둥을 빼서 위 오른쪽 열(`[true, false, true]`)을 만든다.
- `LadderGame`이 줄마다 이 목록을 `LineShape(bridges)`로 감싸 `LadderShape.lines`에 담는다. View는 `Point`를 모르고 칸 목록만 본다.

## 다이어그램

```mermaid
classDiagram
    LadderGame --> Names
    LadderGame --> Ladder
    LadderGame ..> LadderShape : 만든다
    LadderGame ..> LineShape : 만든다
    LadderShape --> LineShape
    Names --> Name
    Ladder --> Line
    Line --> Point
    Ladder ..> Height
    Ladder ..> LineStrategy
    Line ..> LineStrategy
    Point ..> LineStrategy
    LineStrategy <|.. RandomLineStrategy
    class Name {
        -String name
        +equals(Object) boolean
        +toString() String
    }
    class Names {
        -List~Name~ names
        +size() int
        +toStrings() List~String~
    }
    class Height {
        -int height
        +count() int
    }
    class LineStrategy {
        <<interface>>
        +canDraw() boolean
    }
    class RandomLineStrategy {
        +canDraw() boolean
    }
    class Point {
        -boolean left
        -boolean right
        +hasLeft() boolean
        +hasRight() boolean
        +matchesNext(Point) boolean
        +next(LineStrategy) Point
        +last() Point
        +equals(Object) boolean
    }
    class Line {
        -List~Point~ points
        +width() int
        +toBridges() List~Boolean~
        +equals(Object) boolean
    }
    class Ladder {
        -List~Line~ lines
        +width() int
        +toBridges() List~List~Boolean~~
        +equals(Object) boolean
    }
    class LadderGame {
        -Names names
        -Ladder ladder
        +shape() LadderShape
    }
    class LadderShape {
        <<record>>
        +names List~String~
        +lines List~LineShape~
    }
    class LineShape {
        <<record>>
        +bridges List~Boolean~
    }
```

## 구현 순서
1. Name — 참여자 이름 하나, 1~5글자 (의존 없음)
2. Names — 쉼표로 구분한 참여자 목록, 일급 컬렉션. 2명 이상, 중복 없음 (Name)
3. Height — 사다리 높이, 1 이상 (의존 없음)
4. Point — 기둥 하나. 왼쪽·오른쪽 가로 라인 여부를 갖고, 양쪽 동시 라인을 막는다. 다음 기둥과 마지막 기둥을 만든다 (LineStrategy)
5. Line — 사다리 한 줄. 기둥(Point) 목록 일급 컬렉션. 이웃 기둥끼리 맞물리게 한다 (Point, LineStrategy)
   - LineStrategy — 가로 라인을 놓을지 정하는 인터페이스. 규칙이 없어 Line 묶음에서 만든다.
6. Ladder — 높이만큼의 Line 목록 (Line, Height, LineStrategy)
7. LadderGame — 참여자와 사다리를 묶고, 출력용 LadderShape를 만든다 (Names, Ladder)
   - LadderShape — 출력용 자료 구조(record). 함수 없음. 도메인 객체와 구분해 `nextstep.ladder.dto` 패키지에 둔다.
   - LineShape — 줄 하나의 칸마다 가로 라인 여부를 담는 출력용 record. LadderGame이 `ladder.toBridges()`를 줄마다 감싸서 만든다.
8. UI / Application — `nextstep.ladder.view`의 InputView·ResultView, `domain`의 RandomLineStrategy, `nextstep.ladder`의 LadderApplication. 잘못된 입력은 Application이 잡아 `[ERROR] 메시지`를 출력하고 그 입력만 다시 받는다

## 확인 필요
- [x] Q1. 이름 앞뒤 공백("pobi, honux")은? — 답: 공백을 제거하고 검증 (사용자 2026-12-06)
- [x] Q2. 참여자 최소 인원은? — 답: 2명 이상, 1명이면 예외 (사용자 2026-12-06)
- [x] Q3. 같은 이름이 두 번 들어오면? — 답: 예외 (사용자 2026-12-06)
- [x] Q4. 이름 출력 정렬은? — 답: 6칸 오른쪽 정렬로 이름 끝을 기둥에 맞춤 (사용자 2026-12-06)
- [x] Q5. 사다리 높이 0 이하는? — 답: 예외, 최소 1 (사용자 2026-12-06)
- [x] Q6. View에 넘길 자료는? — 답: LadderGame이 DTO `LadderShape`(record) 하나로 넘김 (사용자 2026-12-06)
- [x] Q7. 칸의 가로 라인 여부 표현은? — 답: `Boolean` 그대로 (사용자 2026-12-06)
- [x] Q8. 이름·사다리를 묶는 루트 객체 `LadderGame`을 둘까? — 답: 둔다. Application이 LadderGame 하나에만 메시지를 보냄 (사용자 2026-12-06)
- [x] Q9. Ladder가 높이만큼 Line을 만들 때 Height의 숫자는? — 답: `Names.size()`처럼 `Height.count()`로 높이 수를 알려 주고, Ladder가 그만큼 Line을 만듦 (사용자 2026-12-07)
- [x] Q10. coding-rule의 "-er/-or로 끝나는 이름은 가능한 피한다"에 `LineGenerator`가 걸린다. 이름을 바꿀까? — 답: `LineStrategy`(실행용은 `RandomLineStrategy`)로 바꿈 (사용자 2026-12-07)
- [x] Q11. 주 생성자로 폭이 안 맞는 사다리·게임을 만들 수 있다. 막을까? — 답: 막는다. `Line`·`Ladder`가 폭(기둥 수)을 알려 주고, `Ladder`는 빈 사다리와 줄마다 다른 폭을, `LadderGame`은 이름 수와 사다리 폭이 다른 것을 주 생성자에서 예외로 막음 (사용자 2026-12-07)
- [x] Q12. `Line`을 가로 칸 없이(기둥 1개 이하) 만들 수 있다. 막을까? — 답: 막는다. `Line` 주 생성자에서 빈 목록을 예외로 막음. 사다리 쪽 생성자 파라미터는 `countOfPerson` 대신 `width`(기둥 수)로 부름 (사용자 2026-12-07)
- [x] Q13. 칸마다 `Boolean`을 기둥 단위 `Point(left, right)`로 포장할까? — 답: 포장한다. `Point`는 양쪽 동시 라인을 막고, `Line`은 `List<Point>` 일급 컬렉션으로 이웃 맞물림과 양 끝을 검증. 2단계 이동 규칙(`move`)을 `Point`에 둘 자리를 미리 만든다. Q7의 `Boolean`은 출력 자료(`LadderShape`)에만 남음 (사용자 2026-12-07)
- [x] Q14. `Line`·`Ladder`의 `toPoints()`는 이제 `Point`가 아니라 칸마다 `Boolean`을 돌려줘서 이름이 헷갈린다. 바꿀까? — 답: `toBridges()`로 바꾼다. 칸마다 가로 라인(다리) 여부를 돌려준다는 뜻 (사용자 2026-12-07)
- [x] Q15. 테스트에서 줄을 만들 때 `new Line(List.of(true, false, true))`를 계속 쓸 수 없다(`Line(List<Point>)`와 타입 소거가 겹쳐 컴파일 안 됨). 어떻게 할까? — 답: 부 생성자를 `Line(Boolean... bridges)`(칸마다 라인 여부)로 바꿔 `new Line(true, false, true)`로 쓴다. 기존 테스트는 `List.of(...)`만 걷어 낸다 (사용자 2026-12-07)
- [x] Q16. `LadderShape`의 `List<List<Boolean>>`가 읽기 어렵다. 어떻게 할까? — 답: 줄 하나를 출력용 record `LineShape(List<Boolean> bridges)`로 감싼다. 도메인 `Point`는 DTO에 넣지 않는다(View가 도메인을 모르게). `Ladder`는 DTO를 모르고, `LadderGame`이 변환한다 (사용자 2026-12-07)
- [x] Q17. 전략으로 줄을 만들 때 "앞 기둥 오른쪽 = 다음 기둥 왼쪽" 계산을 누가 할까? — 답: `Point`가 `next(lineStrategy)`, `last()` 인스턴스 메서드로 다음 기둥을 만든다. `Line`은 첫 기둥만 만들고 이어 붙인다. 2단계 `move()`도 `Point`에 둔다 (사용자 2026-12-07)
- [x] Q18. 2단계에서 "실행 결과"(누가 무엇에 당첨됐나)가 생기면 사다리 그림 자료 이름 `LadderResult`·`LineResult`·`result()`와 부딪힌다. 바꿀까? — 답: 그림 자료는 `LadderShape`·`LineShape`·`ladderGame.shape()`로 바꾸고, "result"는 2단계 실행 결과에 남겨 둔다 (사용자 2026-12-07)
- [x] Q19. 이름을 모두 6칸 오른쪽 정렬하면 이름 끝이 기둥보다 한 칸 오른쪽에 온다(사다리 줄 앞은 요구사항 예시대로 4칸). 어떻게 맞출까? — 답: 줄 앞 4칸은 그대로 두고 첫 이름만 5칸(4칸 + 기둥 1칸), 나머지는 6칸으로 오른쪽 정렬해 이름 끝을 기둥에 맞춘다 (` pobi honux crong    jk`) (사용자 2026-12-07)
