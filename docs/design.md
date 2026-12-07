# 객체 그래프

## 메시지 찾기
메시지는 "누가 누구에게 무엇을 해 달라고 하는지"이고, 코드에서는 메서드 호출이 된다. 객체보다 메시지를 먼저 찾는다.

### Out → In (출력 화면에서 거꾸로)
화면을 그리려면 누가 무엇을 줘야 하는지 거슬러 올라간다. → 출력에 꼭 필요한 객체(`LadderGame`, `LadderResult`)가 나온다.

| 순서 | 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 왜 이 객체인가 |
|---|---|---|---|---|---|
| 1 | Application → ResultView | 이 자료로 화면을 그려 줘 | `ResultView` | `ResultView.print(result)` | View는 DTO만 안다 |
| 2 | Application | 그릴 자료를 줘 | `LadderGame` | `ladderGame.result()` → `LadderResult` | 이름과 사다리를 둘 다 가진 유일한 객체 |
| 3 | `LadderGame` | 이름들을 문자열로 바꿔 줘 | `Names` | `names.toStrings()` | 게터 대신 스스로 바꿔서 줌(디미터) |
| 4 | `LadderGame` | 줄들을 가로 라인 여부로 바꿔 줘 | `Ladder` | `ladder.toPoints()` | 위와 같음 |
| 5 | `Ladder` | 이 줄의 가로 라인 여부를 줘 | `Line` | `line.toPoints()` | 칸 정보는 Line만 가짐 |

### In → Out (입력값에서 출발)
입력값이 어떤 객체를 거쳐 사다리가 되는지 따라간다. → 검증·조립 책임을 가진 객체(`Name`, `Names`, `Height`, `Line`)가 나온다.

| 순서 | 입력 / 보내는 쪽 | 메시지 | 받는 객체 | 코드 모양 | 지키는 규칙 |
|---|---|---|---|---|---|
| 1 | `"pobi,honux,crong,jk"` | 이름 목록을 만들어 | `Names` | `new Names("pobi,honux,crong,jk")` | 쉼표 분리, 공백 제거, 2명 이상, 중복 없음 |
| 2 | `Names` | 이름 하나를 만들어 | `Name` | `new Name("pobi")` | 1~5글자 |
| 3 | `"5"` | 높이를 만들어 | `Height` | `new Height(5)` | 1 이상 |
| 4 | Application | 사다리 게임을 만들어 | `LadderGame` | `new LadderGame(names, height, lineStrategy)` | — |
| 5 | `LadderGame` | 참여자 수 × 높이 사다리를 만들어 | `Ladder` | `new Ladder(names.size(), height, lineStrategy)` | 높이만큼 줄 |
| 6 | `Ladder` | 한 줄 만들어 | `Line` | `new Line(4, lineStrategy)` | 칸 수 = 참여자 수 - 1, 라인 겹침 금지 |
| 7 | `Line` | 이 칸에 가로 라인을 놓을까? | `LineStrategy` | `lineStrategy.canDraw()` | 왼쪽 칸에 라인이 있으면 묻지 않고 비움 |

### 두 방향이 만나는 곳
`LadderGame`. 입력 쪽에서는 사다리를 조립하는 시작점이고, 출력 쪽에서는 그릴 자료를 내주는 끝점이다. Application은 이 객체 하나에만 메시지를 보낸다.

### 인터페이스 (DIP)
| 역할 | 인터페이스 | 실행에서 | 테스트에서 |
|---|---|---|---|
| 가로 라인을 놓을지 답한다 | `LineStrategy` | `RandomLineStrategy` (Application이 넣어 줌) | `() -> true`, `() -> false` 람다 |

도메인(`Line`, `Ladder`, `LadderGame`)은 인터페이스만 알고 `RandomLineStrategy`는 모른다.

## 자료 모양 (출력 ↔ 객체)
요구사항 실행 결과(4명, 높이 5)가 객체에 어떻게 담기는지 보여 준다.

```
pobi  honux crong   jk
    |-----|     |-----|     Line 1 → [true,  false, true ]
    |     |-----|     |     Line 2 → [false, true,  false]
    |-----|     |     |     Line 3 → [true,  false, false]
    |     |-----|     |     Line 4 → [false, true,  false]
    |-----|     |-----|     Line 5 → [true,  false, true ]
```

| 객체 | 가진 것 | 이 예시에서 |
|---|---|---|
| `Names` | 참여자 `Name` 목록 | 4개 (pobi, honux, crong, jk) |
| `Ladder` | 높이만큼의 `Line` 목록 | 5개 (`Height.count()`) |
| `Line` | 기둥 사이 칸마다 가로 라인 여부 `Boolean` 목록 | 각 3개 (참여자 수 - 1) |

- `Line`에는 `true, true`가 연달아 나올 수 없다(`|-----|-----|`). 가운데 기둥에서 어느 쪽으로 갈지 정할 수 없기 때문이다.
- `ladder.toPoints()`는 위 오른쪽 열을 그대로 `List<List<Boolean>>`로 꺼낸다.

## 다이어그램

```mermaid
classDiagram
    LadderGame --> Names
    LadderGame --> Ladder
    LadderGame ..> LadderResult : 만든다
    Names --> Name
    Ladder --> Line
    Ladder ..> Height
    Line ..> LineStrategy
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
    class Line {
        -List~Boolean~ points
        +width() int
        +toPoints() List~Boolean~
        +equals(Object) boolean
    }
    class Ladder {
        -List~Line~ lines
        +width() int
        +toPoints() List~List~Boolean~~
        +equals(Object) boolean
    }
    class LadderGame {
        -Names names
        -Ladder ladder
        +result() LadderResult
    }
    class LadderResult {
        <<record>>
        +names List~String~
        +lines List~List~Boolean~~
    }
```

## 구현 순서
1. Name — 참여자 이름 하나, 1~5글자 (의존 없음)
2. Names — 쉼표로 구분한 참여자 목록, 일급 컬렉션. 2명 이상, 중복 없음 (Name)
3. Height — 사다리 높이, 1 이상 (의존 없음)
4. Line — 사다리 한 줄. 칸마다 가로 라인 여부를 갖고, 이웃한 라인이 겹치지 않게 한다 (LineStrategy)
   - LineStrategy — 가로 라인을 놓을지 정하는 인터페이스. 규칙이 없어 Line 묶음에서 만든다.
5. Ladder — 높이만큼의 Line 목록 (Line, Height, LineStrategy)
6. LadderGame — 참여자와 사다리를 묶고, 출력용 LadderResult를 만든다 (Names, Ladder)
   - LadderResult — 출력용 자료 구조(record). 함수 없음. 도메인 객체와 구분해 `nextstep.ladder.dto` 패키지에 둔다.
7. UI / Application — InputView, ResultView, RandomLineStrategy, LadderApplication

## 확인 필요
- [x] Q1. 이름 앞뒤 공백("pobi, honux")은? — 답: 공백을 제거하고 검증 (사용자 2026-12-06)
- [x] Q2. 참여자 최소 인원은? — 답: 2명 이상, 1명이면 예외 (사용자 2026-12-06)
- [x] Q3. 같은 이름이 두 번 들어오면? — 답: 예외 (사용자 2026-12-06)
- [x] Q4. 이름 출력 정렬은? — 답: 6칸 오른쪽 정렬로 이름 끝을 기둥에 맞춤 (사용자 2026-12-06)
- [x] Q5. 사다리 높이 0 이하는? — 답: 예외, 최소 1 (사용자 2026-12-06)
- [x] Q6. View에 넘길 자료는? — 답: LadderGame이 DTO `LadderResult`(record) 하나로 넘김 (사용자 2026-12-06)
- [x] Q7. 칸의 가로 라인 여부 표현은? — 답: `Boolean` 그대로 (사용자 2026-12-06)
- [x] Q8. 이름·사다리를 묶는 루트 객체 `LadderGame`을 둘까? — 답: 둔다. Application이 LadderGame 하나에만 메시지를 보냄 (사용자 2026-12-06)
- [x] Q9. Ladder가 높이만큼 Line을 만들 때 Height의 숫자는? — 답: `Names.size()`처럼 `Height.count()`로 높이 수를 알려 주고, Ladder가 그만큼 Line을 만듦 (사용자 2026-12-07)
- [x] Q10. coding-rule의 "-er/-or로 끝나는 이름은 가능한 피한다"에 `LineGenerator`가 걸린다. 이름을 바꿀까? — 답: `LineStrategy`(실행용은 `RandomLineStrategy`)로 바꿈 (사용자 2026-12-07)
- [x] Q11. 주 생성자로 폭이 안 맞는 사다리·게임을 만들 수 있다. 막을까? — 답: 막는다. `Line`·`Ladder`가 폭(기둥 수)을 알려 주고, `Ladder`는 빈 사다리와 줄마다 다른 폭을, `LadderGame`은 이름 수와 사다리 폭이 다른 것을 주 생성자에서 예외로 막음 (사용자 2026-12-07)
- [x] Q12. `Line`을 가로 칸 없이(기둥 1개 이하) 만들 수 있다. 막을까? — 답: 막는다. `Line` 주 생성자에서 빈 목록을 예외로 막음. 사다리 쪽 생성자 파라미터는 `countOfPerson` 대신 `width`(기둥 수)로 부름 (사용자 2026-12-07)
