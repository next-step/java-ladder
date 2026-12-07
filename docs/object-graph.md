# Object Graph 설계

## 다이어그램

```mermaid
graph TD
    subgraph UI 계층
        LadderController --> InputView
        LadderController --> ResultView
    end

    LadderController --> Participants
    LadderController --> Ladder

    Participants -->|일급 컬렉션| Name
    Ladder -->|일급 컬렉션| Line
    Ladder --> Height
    Line -->|생성 시 사용| LineGenerator
```

- 도메인(Participants, Ladder, Line, Name, Height)은 UI 계층에 의존하지 않는다.
- 의존 방향은 UI → 도메인 단방향이다.

## 객체별 책임

### Name (원시값 포장: String)
- 참여자 이름을 보관하고, 생성 시 검증한다 (공백·빈 값 불가, 최대 5글자).
- 출력 폭 계산을 위한 길이 정보를 제공한다.
- 포장 근거: 유효성 검증(5자 제한)이라는 도메인 규칙이 있다.

### Participants (일급 컬렉션: List\<Name\>)
- 참여자 이름 목록을 보관한다. 쉼표로 구분된 입력 문자열을 Name 목록으로 변환하는 부생성자(정적 팩토리)를 제공한다.
- 참여자 수를 제공한다 → 사다리 폭(한 줄의 지점 수 = 참여자 수 - 1)을 결정하는 데 협력한다.
- 최소 2명 이상인지 검증한다.

### Height (원시값 포장: int)
- 사다리 높이를 보관하고, 생성 시 검증한다 (1 이상).
- 포장 근거: 양수 검증이라는 도메인 규칙이 있다.

### LineGenerator (인터페이스)
- 한 지점에 가로 라인을 놓을지(boolean)를 결정하는 전략.
- 구현체 RandomLineGenerator는 무작위로 결정한다. 테스트에서는 고정값 구현체로 대체해 사다리 모양을 결정적으로 검증한다.
- 이름 근거: 특정 객체에 속하지 않는 생성 행위이며 대체할 개념 이름이 없어 -or 접미사 예외를 적용.

### Line (가로줄 한 층)
- 한 층의 가로 라인 유무 목록(List\<Boolean\>)을 보관한다.
  - boolean 값 자체는 검증·행위가 없으므로 포장하지 않는다(도메인 규칙의 포장 기준 적용). 겹침 금지 검증은 Line의 책임이다.
- 생성 시 LineGenerator와 협력하되, 직전 지점에 라인이 있으면 현재 지점에는 라인을 놓지 않는다 (|-----|-----| 금지).
- 완성된 목록이 겹침 규칙을 만족하는지 검증한다.
- 출력을 위해 각 지점의 라인 유무를 제공한다.

### Ladder (일급 컬렉션: List\<Line\>)
- Height만큼의 Line을 보관한다.
- 부생성자에서 Height·참여자 수·LineGenerator를 받아 Line들을 생성한다.
- 출력을 위해 Line 목록을 제공한다.

## UI 계층 (todo에는 포함하지 않음)

### InputView
- 참여자 이름 문자열과 최대 사다리 높이를 입력받는다.

### ResultView
- 참여자 이름을 5자 폭 기준으로 출력하고, 사다리를 `|-----|     |` 형태로 출력한다.

### LadderController
- 입력 → Participants·Height·Ladder 생성 → 출력의 흐름을 조립한다.

## 구현 순서

의존성이 없는 말단 객체부터 구현한다.

1. Name
2. Participants
3. Height
4. LineGenerator (+ RandomLineGenerator)
5. Line
6. Ladder
7. InputView / ResultView / LadderController (UI — todo 제외)