# 사다리 3단계 - 사다리(인터페이스) TODO

> 기능은 2단계와 같고 구조만 바꾸는 리팩터링이다. 매 묶음마다 기존 테스트가 모두 통과해야 한다. 2단계 리뷰 반영은 맨 앞, 1·2단계 TODO는 맨 아래에 접어 두었다.

## 2단계 리뷰 반영 (PR #2446)
> domain이 dto를 import하지 않게 의존 방향을 dto → domain으로 뒤집는다 (Q29). 도메인은 기본 값으로 바꾸는 메시지만 두고, DTO는 도메인 객체를 받는 부 생성자로 만든다
- [x] coding-rule에 "domain은 dto, view 같은 바깥 패키지에 의존하지 않는다"를 추가한다. (리뷰 반영)
- [x] Participants·LadderGame은 `toShape()`/`shape()` 대신 이름·실행 결과·가로 라인 여부를 기본 값 목록으로 알려 준다. (리뷰 반영)
- [x] LadderResult는 `PlayerResult` 대신 이름의 실행 결과(`prizeOf`)와 전체 결과(`toMap`)를 알려 준다. (리뷰 반영)
- [x] 게임으로 출력 자료를 만든다. (`new LadderShape(ladderGame)`) (실행 확인)
- [x] Application이 DTO를 만들어 View에 넘긴다. (실행 확인)

## Direction (2단계 리뷰 반영, PR #2446)
> Point의 move() if문을 없앤다. 기둥은 왼쪽·오른쪽·아래 중 한 방향만 가지므로 boolean 두 개 대신 Direction 하나로 들고, 옮기는 일은 Direction이 한다 (Q30)
- [x] 왼쪽·오른쪽 가로 라인 여부로 방향을 정한다. (true,false → LEFT / false,true → RIGHT / false,false → DOWN) (PR #2446)
- [x] 양쪽에 가로 라인이 모두 있으면 예외 (true,true → 실패)
- [x] 방향대로 위치를 옮긴다. (위치 1에서 LEFT → 0, RIGHT → 2, DOWN → 1)
- [x] Point는 Direction 하나를 들고 move()를 Direction에 맡긴다. 기존 Point 테스트는 그대로 통과한다. (리팩토링)

## engine 패키지 이동
> 사다리 핵심 로직(위치만 다루는 부분)을 engine으로 뗀다. 기존 `Ladder` 클래스는 인터페이스 이름에 자리를 내주고 `LineLadder`가 된다 (Q34, Q35)
- [x] `Ladder`를 `LineLadder`로, `LadderTest`를 `LineLadderTest`로 이름을 바꾸고 기존 테스트가 그대로 통과한다. (리팩토링)
- [x] `Point`, `Direction`, `Line`, `LineLadder`, `Height`, `LineStrategy`, `RandomLineStrategy`와 그 테스트를 `nextstep.ladder.engine`으로 옮기고 기존 테스트가 그대로 통과한다. (리팩토링)
- [x] engine 패키지는 바깥 패키지를 import하지 않는다. (engine의 import 검색 → `nextstep.ladder.domain`, `dto`, `view` 없음) (리팩토링)

## Ladder
> 엔진 기능을 정한 인터페이스(`width`, `move`, `toBridges`). `LineLadder`가 구현한다. 공통 테스트 `LadderTest`는 `@ParameterizedTest`로 구현 목록을 받아 같은 검증을 돌린다. 이 묶음에서는 `LineLadder` 하나로 시작한다 (Q31, Q37)
- [x] 사다리 폭(기둥 수)을 알려 준다. (요구사항 예시 사다리 → 4)
- [x] 시작 위치에서 끝까지 타고 도착 위치를 알려 준다. (요구사항 예시 사다리: 0 → 0 / 1 → 3 / 2 → 2 / 3 → 1)
- [x] 줄마다 가로 라인 여부를 알려 준다. (요구사항 예시 사다리 → [[true,false,true], [false,true,false], [true,false,false], [false,true,false], [true,false,true]])

## ArrivalLadder
> 두 번째 구현. `LineLadder`를 감싸고, 만들 때 시작 위치마다 도착 위치를 계산해 두어 `move`는 꺼내기만 한다. 그림·폭·생성 검증은 감싼 `LineLadder`에 맡긴다 (Q32, Q36)
- [x] 줄 목록으로 만들고 공통 테스트(`LadderTest`)의 구현 목록에 더해 폭·도착 위치·가로 라인 여부 검증을 모두 통과한다. (요구사항 예시 사다리 → `LineLadder`와 같은 결과)
- [x] 폭·높이·전략으로 만들 수 있다. (폭 3, 높이 2, 항상 false 전략 → 폭 3, 0 → 0 / 1 → 1 / 2 → 2)
- [x] 폭 밖의 위치면 예외 (폭 3 사다리: -1, 3 → 실패) (직접 정한 부분, Q26)

## LadderFactory
> 폭(참여자 수)으로 엔진을 만드는 인터페이스. 높이·전략·어느 구현인지는 람다가 가진다 (Q39)
- [x] 폭으로 사다리를 만든다. (`width -> new LineLadder(width, new Height(2), () -> false)`, 폭 3 → 폭 3, 줄 2개)

## LadderGame
> 필드 타입을 인터페이스 `Ladder`로 바꾸고, `LadderFactory`로 엔진을 만든다. `LadderGame`은 engine의 `Ladder`, `LadderFactory`만 안다. 테스트는 검증 내용 그대로, 생성 코드만 람다로 바꾼다 (Q27, Q39)
- [x] 문자열 이름·실행 결과와 `LadderFactory`로 게임을 만든다. 기존 원시값 생성 테스트를 람다로 바꾼다. (`"pobi,jk"`, `"꽝,5000"`, `width -> new LineLadder(width, new Height(2), () -> true)` → 이름 ["pobi", "jk"]) (리팩토링)
- [x] 사다리 폭은 참여자 수를 따른다. (pobi,honux,jk 와 꽝,5000,3000, 높이 1, 항상 false 전략 → [[false, false]])
- [x] 어느 구현으로 만들어도 같은 결과가 나온다. (요구사항 예시 사다리를 `ArrivalLadder`로 → pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000)
- [x] `LadderGame`은 engine 구현 클래스와 `Height`, `LineStrategy`를 import하지 않는다. (domain의 import 검색 → engine은 `Ladder`, `LadderFactory`만) (리팩토링)

## UI / Application
- [x] 높이를 입력받아 `ArrivalLadder`를 만드는 `LadderFactory` 람다를 `LadderGame`에 넣는다. 실행 결과는 2단계와 같다. (실행 확인) (Q38)
- [x] 잘못된 이름·실행 결과·높이·조회 입력은 2단계처럼 `[ERROR] 메시지`를 출력하고 다시 묻는다. (실행 확인)

## 3단계 코드 점검 리팩토링
> 구현을 끝낸 뒤 coding-rule로 점검해 고친다. 결과 만들기는 이름·실행 결과를 가진 `Participants`에게 맡기고, 결과는 기본 값으로 내보낸다. 기능은 그대로다 (Q40, Q41, Q42)
- [x] 참여자가 사다리를 받아 이름별 실행 결과를 만든다. (pobi,honux,crong,jk 와 꽝,5000,꽝,3000, 요구사항 예시 사다리 → pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000) (Q40)
- [x] `LadderGame.play()`는 참여자에게 맡기고, `Participants`는 위치로 이름·실행 결과를 꺼내 주지 않는다. (`nameAt`, `prizeAt` 제거) (리팩토링)
- [x] 전체 결과를 이름·실행 결과 문자열로 바꾼다. 참여자 순서를 지킨다. (pobi : 꽝, honux : 3000 → {"pobi"="꽝", "honux"="3000"}) `toMap()`은 없앤다 (Q41)
- [x] 같은 줄로 만든 `ArrivalLadder`는 같다. (요구사항 예시 줄 두 번 → equals, hashCode 같음) (Q42)
- [x] 위치 범위 검증을 `Line`과 `ArrivalLadder`가 한 곳의 코드로 같이 쓴다. 기존 범위 테스트는 그대로 통과한다. (리팩토링, Q42)
- [x] 이름·실행 결과 칸 너비를 가로 라인(`BRIDGE`) 길이에서 정한다. 출력은 그대로다. (실행 확인)
- [x] `ArrivalLadder`는 만들 때만 `LineLadder`를 쓰고 도착 위치와 가로 라인 여부만 가진다. 기존 공통 테스트(`LadderTest`)와 `ArrivalLadderTest`가 그대로 통과한다. (리팩토링, Q43)
- [x] `ArrivalLadder`는 어떤 `Ladder` 구현이든 받아 도착 위치를 미리 계산한다. (요구사항 예시 줄의 `ArrivalLadder`를 다시 `ArrivalLadder`로 → 0 → 0 / 1 → 3 / 2 → 2 / 3 → 1) (Q44)
- [x] `ArrivalLadder`는 engine의 다른 구현 클래스를 모른다. 부 생성자를 없애고 조립은 Application과 테스트가 한다. (`width -> new ArrivalLadder(new LineLadder(width, height, new RandomLineStrategy()))`) (리팩토링, Q44)

## 2단계 (완료)
<details>
<summary>2단계 - 사다리(게임 실행) TODO 펼치기</summary>

### LadderGame (1단계 리뷰 반영)
> 2단계 기능을 더하기 전에 1단계 코드(레거시)부터 리뷰대로 정리한다. 원시값 부 생성자로 테스트를 간단히 한다 (PR #2444, Q27)
- [x] 문자열 이름과 숫자 높이로 게임을 만들 수 있다. 기존 테스트를 원시값 생성으로 바꾼다. ("pobi,jk", 2, 항상 true 전략 → names ["pobi", "jk"]) (리뷰 반영)

### Point
> 사다리 타기의 가장 작은 단위. 기둥은 왼쪽·오른쪽 라인을 동시에 가질 수 없어서(Q13) 갈 곳이 하나로 정해진다
- [x] 왼쪽 라인이 있는 기둥에서는 왼쪽으로 한 칸 간다. (true,false 기둥, 위치 2 → 1)
- [x] 오른쪽 라인이 있는 기둥에서는 오른쪽으로 한 칸 간다. (false,true 기둥, 위치 1 → 2)
- [x] 라인이 없는 기둥에서는 그대로 내려간다. (false,false 기둥, 위치 1 → 1)

### Line
- [x] 위치에서 한 줄 내려간 위치를 알려 준다. (true,false,true 줄: 0 → 1 / 1 → 0 / 2 → 3 / 3 → 2)
- [x] 폭 밖의 위치면 예외 (true,false,true 줄: -1, 4 → 실패) (직접 정한 부분, Q26)

### Ladder
- [x] 시작 위치에서 사다리를 끝까지 타고 도착 위치를 알려 준다. (요구사항 예시 사다리: 0 → 0 / 1 → 3 / 2 → 2 / 3 → 1)

### Prize
> 실행 결과 하나. 이름과 같은 규칙이 붙는 문자열이라 포장 (Q22)
- [x] 1~5글자로 실행 결과를 만들 수 있다. (꽝, 5000, 10000 → 성공)
- [x] 5글자를 넘으면 예외 (100000 → 실패) (직접 정한 부분)
- [x] 비어 있거나 공백뿐이거나 null이면 예외 ("", "  ", null → 실패) (직접 정한 부분)
- [x] 앞뒤 공백을 제거한다. (" 꽝 " → 꽝) (직접 정한 부분)
- [x] 실행 결과를 문자열로 바꿀 수 있다. (5000 → "5000")
- [x] 값이 같은 실행 결과는 같다. (꽝 과 " 꽝 " → 같음 / 꽝 과 5000 → 다름) (리팩토링 점검에서 추가)

### Prizes
> 실행 결과 목록 일급 컬렉션. 같은 값(꽝)이 여러 번 나올 수 있다
- [x] 쉼표로 구분한 문자열로 실행 결과 목록을 만든다. 같은 값이 있어도 된다. (꽝,5000,꽝,3000 → 4개)
- [x] 쉼표 사이나 끝에 빈 값이 있으면 예외 (꽝,,5000 → 실패 / 꽝,5000, → 실패) (직접 정한 부분)
- [x] 위치의 실행 결과를 알려 준다. (꽝,5000,꽝,3000 에서 위치 1 → 5000)
- [x] 실행 결과들을 문자열 목록으로 바꾼다. (꽝,5000 → ["꽝", "5000"])

### Names
- [x] 위치의 이름을 알려 준다. (pobi,honux 에서 위치 1 → honux)
- [x] 이름 중에 all이 있으면 예외 (pobi,all → 실패) (직접 정한 부분, Q21)
- [x] 이름이 전체 조회 명령 all인지 알려 준다. (all, " all " → true / pobi → false) (Q21) (리팩토링 점검에서 추가, Name)

### Participants
> 이름과 실행 결과의 짝. "개수가 같다"는 규칙이 짝에 붙어서 묶는다. LadderGame의 인스턴스 변수 2개 규칙도 지킨다 (Q24)
- [x] 이름과 실행 결과로 참여자를 만든다. (pobi,honux 와 꽝,5000 → 성공)
- [x] 이름 수와 실행 결과 수가 다르면 예외 (pobi,honux 와 꽝 → 실패 / pobi,honux 와 꽝,5000,3000 → 실패)
- [x] 참여자 수를 알려 준다. (pobi,honux 와 꽝,5000 → 2)
- [x] 위치의 이름과 실행 결과를 알려 준다. (pobi,honux 와 꽝,5000 에서 위치 1 → honux, 5000)
- [x] 이름들과 실행 결과들을 문자열 목록으로 바꾼다. (pobi,honux 와 꽝,5000 → ["pobi", "honux"], ["꽝", "5000"]) (PR #2446)

### LadderResult
> 이름 → 실행 결과. 조회를 맡는다. 출력용 PlayerResult(record)는 dto가 만든다 (Q29)
- [x] 이름으로 실행 결과를 찾는다. (pobi→꽝, honux→3000 에서 honux → 3000)
- [x] 참여자가 아닌 이름이면 예외 (pobi→꽝 에서 crong → 실패) (직접 정한 부분, Q25)
- [x] 전체 결과를 참여자 순서대로 알려 준다. (pobi→꽝, honux→3000 → {pobi=꽝, honux=3000})

### LadderGame
> 필드를 Names에서 Participants로 바꾼다 (Q24). 원시값 부 생성자에 실행 결과 문자열을 더해 테스트는 원시값으로 쓴다 (Q27). LadderShape에 실행 결과 줄(prizes)을 더한다
- [x] 문자열 이름·실행 결과와 숫자 높이로 게임을 만들고 이름 목록을 알려 준다. ("pobi,jk", "꽝,5000", 2, 항상 true 전략 → ["pobi", "jk"])
- [x] 실행 결과 목록을 알려 준다. ("pobi,jk", "꽝,5000" → ["꽝", "5000"])
- [x] 참여자 수와 사다리 폭이 다르면 예외 (pobi,honux,jk 와 꽝,5000,3000, 폭 2 사다리 → 실패)
- [x] 사다리를 타서 이름별 실행 결과를 만든다. ("pobi,jk", "꽝,5000", 1, 항상 true 전략 → pobi : 5000, jk : 꽝)
- [x] 요구사항 예시 사다리를 타면 예시와 같은 결과가 나온다. (pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000)

### UI / Application
- [x] 실행 결과를 쉼표로 구분해 입력받는다. 잘못되거나 개수가 다르면 실행 결과만 다시 입력받는다. (실행 확인)
- [x] "사다리 결과" 제목 아래 이름 줄, 사다리, 실행 결과 줄을 출력한다. 실행 결과 줄은 이름 줄과 같이 오른쪽 정렬 (실행 확인) (Q23)
- [x] 결과를 보고 싶은 사람 이름을 입력받아 "실행 결과" 아래 그 사람의 실행 결과를 출력한다. (실행 확인)
- [x] all을 입력하면 전체 결과를 `이름 : 결과`로 출력하고 끝낸다. (실행 확인) (Q20)
- [x] 참여자가 아닌 이름이면 `[ERROR] 메시지`를 출력하고 다시 묻는다. (실행 확인) (Q25)

</details>

## 1단계 (완료)
<details>
<summary>1단계 - 사다리(생성) TODO 펼치기</summary>

### Name
> 참여자 이름. 1~5글자 규칙이 붙는 문자열이라 포장
- [x] 1~5글자로 이름을 만들 수 있다. (a, pobi, honux → 성공)
- [x] 5글자를 넘으면 예외 (abcdef → 실패)
- [x] 비어 있거나 공백뿐이거나 null이면 예외 ("", "  ", null → 실패)
- [x] 앞뒤 공백을 제거하고 검증한다. (" honux " → honux) (직접 정한 부분)
- [x] 이름을 문자열로 바꿀 수 있다. (pobi → "pobi")

### Names
> 참여자 목록 일급 컬렉션
- [x] 쉼표로 구분한 문자열로 참여자 목록을 만든다. (pobi,honux,crong,jk → 4명)
- [x] 참여자가 2명보다 적으면 예외 (pobi → 실패 / pobi,jk → 성공) (직접 정한 부분)
- [x] 같은 이름이 있으면 예외 (pobi,pobi → 실패 / "pobi, pobi" → 실패) (직접 정한 부분)
- [x] 5글자를 넘는 이름이 있으면 예외 (pobi,abcdef → 실패) (Name이 검증)
- [x] 참여자 이름들을 문자열 목록으로 바꾼다. (pobi,honux → ["pobi", "honux"])
- [x] 쉼표 사이나 끝에 빈 이름이 있으면 예외 (pobi,,jk → 실패 / pobi,jk, → 실패) (직접 정한 부분)

### Height
- [x] 1 이상으로 높이를 만들 수 있다. (1, 5 → 성공)
- [x] 1보다 작으면 예외 (0, -1 → 실패) (직접 정한 부분)
- [x] 높이 수를 알려 준다. (5 → 5)

### Point
> 기둥 하나. 왼쪽·오른쪽 가로 라인 여부를 가진다. 양쪽 동시 라인 금지 규칙이 붙어 포장 (Q13)
- [x] 왼쪽·오른쪽 가로 라인 여부로 기둥을 만든다. (false,true / true,false / false,false → 성공)
- [x] 양쪽에 가로 라인이 모두 있으면 예외 (true,true → 실패)
- [x] 왼쪽·오른쪽 가로 라인 여부를 알려 준다. (false,true → 왼쪽 없음, 오른쪽 있음)
- [x] 다음 기둥과 맞물리는지 알려 준다. (false,true 와 true,false → 맞물림 / false,true 와 false,false → 안 맞물림)
- [x] 다음 기둥을 만든다. 내 오른쪽 라인이 다음 기둥의 왼쪽 라인이 되고, 오른쪽 라인이 있으면 전략에 묻지 않고 비운다. (false,true + 항상 true 전략 → true,false / false,false + 항상 true 전략 → false,true)
- [x] 마지막 기둥을 만든다. 오른쪽 라인은 없다. (false,true → true,false / false,false → false,false)

### Line
> 사다리 한 줄. 기둥(Point) 목록 일급 컬렉션. 가로 라인을 놓을지 정하는 LineStrategy 인터페이스도 이 묶음에서 만든다
> Point로 바꾸면서 기존 테스트는 `new Line(true, false, true)`(칸마다 라인 여부) 부 생성자로 만든다
- [x] 가로 라인 여부 목록으로 한 줄을 만들 수 있다. (true,false,true → 성공)
- [x] 가로 라인이 이웃해서 겹치면 예외 (true,true,false → 실패)
- [x] 폭과 생성 전략으로 폭 - 1 칸의 줄을 만든다. (폭 4, 항상 false 전략 → false,false,false)
- [x] 전략이 가로 라인을 놓으라고 해도 바로 왼쪽에 라인이 있으면 비운다. (폭 4, 항상 true 전략 → true,false,true)
- [x] 줄을 가로 라인 여부 목록으로 바꾼다. (true,false,true → [true, false, true])
- [x] 줄의 폭(기둥 수)을 알려 준다. (true,false,true → 4)
- [x] 가로 칸이 하나도 없으면(기둥 1개 이하) 예외 ([] → 실패) (직접 정한 부분)
- [x] 기둥 목록으로 한 줄을 만든다. (P(F,T), P(T,F) → 성공)
- [x] 이웃한 기둥끼리 맞물리지 않으면 예외 (P(F,T), P(F,F) → 실패)
- [x] 첫 기둥에 왼쪽 라인이 있거나 마지막 기둥에 오른쪽 라인이 있으면 예외 (P(T,F), P(F,F) → 실패 / P(F,F), P(F,T) → 실패)
- [x] 생성 전략으로 만든 줄도 기둥 목록으로 같다. (폭 4, 항상 true 전략 → P(F,T), P(T,F), P(F,T), P(T,F))

### Ladder
- [x] 폭과 높이로 높이만큼 줄을 가진 사다리를 만든다. (폭 4, 높이 5, 항상 false 전략 → 줄 5개, 각 false,false,false)
- [x] 사다리를 줄마다 가로 라인 여부 목록으로 바꾼다. (폭 2, 높이 2, 항상 true 전략 → [[true], [true]])
- [x] 줄이 하나도 없으면 예외 ([] → 실패) (직접 정한 부분)
- [x] 줄마다 폭이 다르면 예외 ([true] 와 [true, false] → 실패) (직접 정한 부분)
- [x] 사다리 폭(기둥 수)을 알려 준다. (폭 4, 높이 2 → 4)

### LadderGame
> 참여자와 사다리를 묶는 루트 객체. Application은 이 객체에만 메시지를 보낸다. 출력용 LadderShape와 줄 하나를 담는 LineShape(record)도 이 묶음에서 만든다 (Q16)
- [x] 출력 자료에 참여자 이름 목록이 담긴다. (pobi,jk, 높이 2, 항상 true 전략 → names ["pobi", "jk"])
- [x] 출력 자료에 사다리의 가로 라인 여부가 담긴다. (pobi,jk, 높이 2, 항상 true 전략 → lines [[true], [true]])
- [x] 사다리 폭은 참여자 수를 따른다. (pobi,honux,jk, 높이 1, 항상 false 전략 → lines [[false, false]])
- [x] 이름 수와 사다리 폭이 다르면 예외 (pobi,honux,jk 와 폭 2 사다리 → 실패) (직접 정한 부분)

### UI / Application
- [x] 참여할 사람 이름을 쉼표로 구분해 입력받는다. (실행 확인)
- [x] 최대 사다리 높이를 입력받는다. 숫자가 아니면 다시 입력받는다. (실행 확인)
- [x] RandomLineStrategy로 가로 라인을 랜덤하게 놓는다. (실행 확인)
- [x] 참여자 이름을 6칸 오른쪽 정렬로 출력한다. 첫 이름은 줄 앞 4칸 + 기둥 1칸에 맞춰 5칸 (실행 확인) (Q19)
- [x] 사다리를 이름 폭에 맞춰 출력한다. 줄 앞은 4칸, 라인 있음 `|-----`, 없음 `|     `, 끝은 `|` (실행 확인)
- [x] 잘못된 입력은 `[ERROR] 메시지`를 출력하고 다시 입력받는다. (실행 확인)

</details>
