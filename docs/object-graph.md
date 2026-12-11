# Object Graph 설계

step2(실행 결과 매칭·조회) 설계에 step3(리뷰 반영 + 멀티 엔진 분리)를 반영한 버전.

- 리뷰 반영: `Ladder.play()` → `MatchingResult` 도입, 매핑 책임을 `GameResult`로 일원화,
  `LadderGame`·`EndPositions` 삭제.
- 멀티 엔진: UI 팀은 `engine` 패키지의 인터페이스만 보고 개발하고,
  구현체는 팩토리 한 곳에서만 선택한다.

## 패키지 의존성

```mermaid
graph TD
    APP[LadderApplication]

    subgraph UI_LAYER[ui - engine 타입에만 의존]
        CONTROLLER[LadderController]
        VIEW[InputView · ResultView]
    end

    ENGINE[engine<br/>인터페이스만]
    FACTORY[factory]

    subgraph IMPL[엔진 구현체 - 서로를 모름]
        DOMAINENGINE[domainengine]
        BITENGINE[bitengine]
    end

    DOMAIN[domain]

    APP --> CONTROLLER
    APP --> FACTORY
    CONTROLLER --> VIEW
    CONTROLLER --> ENGINE
    VIEW --> ENGINE
    FACTORY -- 구현체 선택. 한 줄 교체 --> DOMAINENGINE
    FACTORY -.-> BITENGINE
    DOMAINENGINE --> ENGINE
    BITENGINE --> ENGINE
    DOMAINENGINE -- 어댑터. 기존 도메인에 위임 --> DOMAIN
```

- 의존 방향은 전부 `engine`(추상)을 향한다. 구현체 교체가 UI에 전파되지 않는 이유다 (DIP).
- `ui` 패키지(LadderController, InputView, ResultView)는 UI 팀의 소유 영역으로,
  `engine`과 JDK 타입만 import한다. 구현체 패키지를 하나 지워도
  main 소스는 factory의 import 한 줄만 영향을 받는다.
- `domain`은 아무 패키지에도 의존하지 않는 순수 도메인이고, `domainengine`만 이를 사용한다.
- `bitengine`은 `domain`을 재사용하지 않는 독자 구현이다. 두 구현체는 서로의 존재를 모른다.

## engine 패키지 (인터페이스만 — UI 팀이 보는 전부)

```mermaid
graph TD
    LadderEngine -- "create: names, prizes, height" --> LadderGame
    LadderGame -- "names / prizes / rows<br/>prizeOf / allResults" --> JDK["JDK 타입만<br/>List, Map, String, Boolean"]
```

#### LadderEngine
- `create(names, prizes, height)`: 입력으로 게임 한 판을 생성한다. 무작위성은 이 시점에 소비·고정된다.

#### LadderGame
- `names()` / `prizes()`: 입력 순서가 유지된 참여자·상품 목록 (출력용).
- `rows()`: 사다리 모양 — 행마다 가로대 유무(`List<List<Boolean>>`). view가 이걸로 사다리를 그린다.
- `prizeOf(name)`: 개인별 결과. 없는 이름이면 예외.
- `allResults()`: 참여자 순서가 유지된 (이름 → 상품) 매핑 — "all" 출력용.
- 시그니처가 JDK 타입뿐이므로 UI는 어떤 구현체의 내부 타입도 알 수 없다.

## domain 패키지 (step2까지의 설계, step3 리뷰 반영)

```mermaid
graph TD
    Participants -- "일급 컬렉션" --> Name
    Ladder -- "일급 컬렉션" --> Line
    Ladder -- "play 반환" --> MatchingResult
    Height -- "생성 시 사용" --> Ladder
    Line -- "생성 시 사용" --> LineGenerator
    Line -- "move" --> Position
    MatchingResult -- "일급 컬렉션<br/>Map&lt;Position, Position&gt;" --> Position
    Prizes -- "일급 컬렉션" --> Prize
    GameResult -- "zip 입력" --> Participants
    GameResult -- "zip 입력" --> MatchingResult
    GameResult -- "zip 입력" --> Prizes
    GameResult -- "Map&lt;Name, Prize&gt;" --> Name
    GameResult --> Prize
```

step2에서 달라진 점:

#### Ladder (변경)
- `play()`: 인자 없이 모든 시작 위치의 도착 위치를 `MatchingResult`로 반환한다.
  자기 폭은 `Line.width()`로 스스로 안다 — 외부에서 참여자 수를 주입받던 `endPositions(count)` 제거.
- 생성자가 `Participants` 대신 폭(int)을 받는다. 사다리는 이름을 모른다.

#### MatchingResult (일급 컬렉션: Map\<Position, Position\> — EndPositions 대체)
- "시작 위치 → 도착 위치"라는 사다리 실행 결과 그 자체. List의 index가 시작 위치라는
  암묵적 약속 대신 Map으로 관계를 명시한다.
- 생성 시 도착 위치가 0~n-1의 순열임을 검증한다.
- `endPositionOf(startPosition)`: 도착 위치를 반환한다. 없는 시작 위치면 예외.

#### GameResult (변경 — LadderGame의 책임 흡수)
- 사다리 실행 결과(`MatchingResult`)에 따라 참가자와 상품을 매핑하는 책임의 주인.
- zip 시점에 참여자 수와 실행 결과 수의 일치를 검증한다 (관계 불변식이 데이터 곁으로 이동).

#### LadderGame / EndPositions (삭제)
- LadderGame: 검증이 GameResult로 이동하자 단순 위임만 남아 존재 이유가 사라졌다.
  조립은 호출부(어댑터)가 `new GameResult(participants, ladder.play(), prizes)` 한 줄로 한다.
- EndPositions: MatchingResult로 대체.

## domainengine 패키지 (구현체 1 — 기존 도메인 어댑터)

```mermaid
graph TD
    DomainLadderEngine -- "create" --> DomainLadderGame
    DomainLadderGame -- "String ↔ 값 객체 변환 후 위임" --> DOMAIN["domain<br/>Participants · Prizes · Ladder<br/>· MatchingResult · GameResult"]
```

#### DomainLadderEngine / DomainLadderGame
- `engine` 인터페이스와 `domain` 사이의 어댑터. 변환(String ↔ Name/Prize, rows ↔ Line)만 하고
  검증·사다리 타기·매핑은 전부 기존 도메인 객체가 수행한다.
- 내부 자료구조: `List<Line>` (행마다 `List<Boolean>`).

## bitengine 패키지 (구현체 2 — 독자 도메인)

```mermaid
graph TD
    BitLadderEngine -- "create" --> BitLadderGame
    BitLadderGame -- "이름↔상품 매핑 / 입력 검증" --> BitLadder
    BitLadder -- "일급 컬렉션 / climb" --> RungRow
    RungRow -- "값 객체: long 비트마스크" --> LONG["long<br/>비트 i = 가로대 유무"]
```

#### RungRow (원시값 포장: long — domain.Line에 대응)
- 한 행의 가로대 배치를 long 비트마스크로 포장한 값 객체.
- 생성 시 검증: 겹침 금지(`rungs & (rungs >>> 1)`), 범위 밖 비트 금지, 참여자 최대 65명(64비트 한계).
- `move(position)`: 해당 행에서 한 칸 이동한 위치를 반환한다.

#### BitLadder (일급 컬렉션: List\<RungRow\> — domain.Ladder에 대응)
- `climb(start)`: 모든 행의 move를 차례로 적용해 도착 위치를 반환한다.
- 모든 행의 가로대 개수가 같음을 검증한다.

#### BitLadderGame
- 이름·상품의 검증(공백·5자·최소 2명·개수 일치)과 도착 위치 ↔ 상품 매핑을 담당한다.
- domain 패키지와 동일한 규칙·예외 메시지를 독자적으로 구현한다 — 어느 엔진을 써도
  UI가 보는 동작이 같아야 하기 때문.

## 테스트 전략

- `LadderEngineTest` 하나가 engine 인터페이스만으로 전 케이스를 검증한다.
  검증 대상 엔진 교체는 상단의 `engine()` / `fixedGame()` 두 메서드만 바꾼다 —
  프로덕션의 팩토리 한 줄 교체와 같은 방식.
- 무작위 사다리는 불변식(크기·겹침 금지·반복 조회 일관성)으로, 사다리 타기 로직은
  고정 모양 fixture 생성자(`(names, prizes, rows)`)로 스냅샷 검증한다 (test-rule: 부생성자 fixture).
- domain 패키지의 기존 단위 테스트는 그대로 유지된다 (domainengine의 하위 도메인 테스트 역할).