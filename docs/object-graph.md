# Object Graph 설계

step1(사다리 생성·출력) 설계에 step2(실행 결과 매칭·조회)를 확장한 버전.

## 다이어그램

```mermaid
graph TD
    subgraph UI["UI 계층"]
        LadderController --> InputView
        LadderController --> ResultView
    end

    subgraph DOMAIN["도메인 계층"]
        LadderGame --> Participants
        LadderGame --> Ladder
        LadderGame --> Prizes
        LadderGame -- "play 결과" --> GameResult

        Participants -- "일급 컬렉션" --> Name
        Ladder -- "일급 컬렉션" --> Line
        Ladder --> Height
        Ladder -- "endPositions 반환" --> EndPositions
        Line -- "생성 시 사용" --> LineGenerator
        Line -- "move" --> Position
        EndPositions -- "일급 컬렉션" --> Position
        Prizes -- "일급 컬렉션" --> Prize
        GameResult -- "부생성자 입력" --> EndPositions
        GameResult --> Name
        GameResult --> Prize
    end

    LadderController --> LadderGame
```

- 도메인은 UI 계층에 의존하지 않는다. 의존 방향은 UI → 도메인 단방향.
- "all" 같은 입력 해석은 UI(Controller)의 책임이고, 도메인은 Name 단위 조회만 안다.

## 객체별 책임

### (step1 — 기존 유지)

#### Name / Participants / Height / LineGenerator / Line / Ladder
기존 설계 유지. step2에서 다음 행위가 추가된다.

#### Line (행위 추가)
- `move(position)`: 해당 층에서 한 칸 이동한 위치를 반환한다.
  - 왼쪽 지점에 가로 라인이 있으면 왼쪽으로, 오른쪽 지점에 있으면 오른쪽으로, 없으면 제자리.
  - 겹침 금지 불변식 덕분에 양쪽에 동시에 라인이 있는 경우는 존재하지 않는다.

#### Ladder (행위 추가)
- `climb(startPosition)`: 모든 Line에 move를 차례로 적용해 도착 위치를 반환한다.
  - "값을 꺼내지 말고 메시지" — 외부에서 lines()를 꺼내 순회하지 않고 Ladder에 시킨다.
- `endPositions(participantCount)`: 전원의 도착 위치를 EndPositions 도메인 타입으로 반환한다.

#### Participants (행위 추가)
- `nameAt(position)`: 위치의 참여자 이름을 반환한다 (도착 위치 ↔ 결과 매칭에 사용).

### (step2 — 신규)

#### Prize (원시값 포장: String)
- 개별 실행 결과("꽝", "5000")를 보관하고, 생성 시 검증한다 (공백·빈 값 불가).
- 포장 근거: 공백 불가 검증이라는 도메인 규칙이 있다.

#### Prizes (일급 컬렉션: List\<Prize\>)
- 실행 결과 목록을 보관한다. 쉼표로 구분된 입력 문자열을 받는 부생성자를 제공한다.
- `prizeAt(position)`: 위치의 결과를 반환한다.
- `count()`: 결과 개수를 제공한다. 참여자 수와의 일치 검증은 관계 불변식이므로
  둘을 모두 아는 LadderGame 조립 시점이 담당한다.

#### Position (원시값 포장: int)
- 사다리 위의 위치. 생성 시 음수가 아님을 검증한다.
- `left()` / `right()`: 좌우로 한 칸 이동한 새 Position을 반환한다 (이동 산술의 주인).
- 포장 근거: 음수 불가 검증 + 이동 계산 행위. int가 참여자 수 등 다른 수와 섞이는 것을 타입으로 방지.
- 불변식 계층: Position은 "0 이상"까지만 보장하고, 상한·순열은 EndPositions의 책임이다.

#### EndPositions (일급 컬렉션: List\<Position\>)
- "모든 참여자가 사다리를 탄 도착 위치"라는 도메인 값. 생성 시 0~n-1의 순열임을 검증한다
  (범위 밖·중복 도착 불가 — 사다리 타기는 자리 섞기이므로).
- 포장 근거: 순열 불변식 검증. 원시 List로 노출하면 받는 쪽이 유효성을 보장받지 못한다.
- `positionAt(시작 위치)`: 도착 위치를 반환한다.

#### LadderGame
- 게임 한 판의 협력을 조립한다 (Participants, Ladder, Prizes 보관).
- 주생성자에서 실행 결과 개수와 참여자 수의 일치를 검증한다 (관계 불변식).
- `play()`: `ladder.endPositions(...)`와 GameResult 부생성자에 위임하는 단순 조립이다.
  - 매핑 로직은 GameResult가, 도착 위치 계산은 Ladder가 담당하므로
    play 자체는 단위 테스트하지 않는다 (test-rule: 단순 위임).
  - 무작위성은 Ladder 생성 시 이미 소비·고정되었으므로, play는 몇 번 불러도 같은 결과다.

#### GameResult (일급 컬렉션: Map\<Name, Prize\>)
- 완성된 게임 결과 스냅샷.
- `prizeOf(name)`: 개인별 결과를 반환한다. 없는 이름이면 예외를 발생시킨다.
- `all()`: 전체 참여자의 (이름, 결과) 목록을 제공한다 — "all" 출력용.

## UI 계층 (todo에는 포함하지 않음)

### InputView (추가)
- 실행 결과 문자열("꽝,5000,꽝,3000")을 입력받는다.
- "결과를 보고 싶은 사람"을 입력받는다.

### ResultView (추가)
- 사다리 아래에 실행 결과 목록을 출력한다.
- 개인별 결과("꽝") 또는 전체 결과("pobi : 꽝" 형식)를 출력한다.

### LadderController (변경)
- 입력 → LadderGame 조립·play → 조회 루프("all"이면 전체 출력 후 종료, 이름이면 개인 결과 출력 후 반복).

## 구현 순서

의존성이 없는 말단 객체부터 구현한다. (step1 객체는 구현 완료)

1. Prize
2. Prizes
3. Line.move (기존 객체 행위 추가)
4. Ladder.climb (기존 객체 행위 추가)
5. Participants.nameAt (기존 객체 행위 추가)
6. GameResult
7. LadderGame
8. InputView / ResultView / LadderController (UI — todo 제외)

구현 후 리팩터링으로 추가된 객체 (테스트 bad smell → 설계 개선, docs/learning 참고):

9. EndPositions — 도착 위치를 일급 값으로 분리 (play 매핑 검증을 사다리 내부 로직과 분리)
10. Position — 위치 원시값 포장 (음수 불가 + left/right 이동 행위)
