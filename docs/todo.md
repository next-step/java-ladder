# 사다리 1단계 - 사다리(생성) TODO

## Name
> 참여자 이름. 1~5글자 규칙이 붙는 문자열이라 포장
- [x] 1~5글자로 이름을 만들 수 있다. (a, pobi, honux → 성공)
- [x] 5글자를 넘으면 예외 (abcdef → 실패)
- [x] 비어 있거나 공백뿐이거나 null이면 예외 ("", "  ", null → 실패)
- [x] 앞뒤 공백을 제거하고 검증한다. (" honux " → honux) (직접 정한 부분)
- [x] 이름을 문자열로 바꿀 수 있다. (pobi → "pobi")

## Names
> 참여자 목록 일급 컬렉션
- [x] 쉼표로 구분한 문자열로 참여자 목록을 만든다. (pobi,honux,crong,jk → 4명)
- [x] 참여자가 2명보다 적으면 예외 (pobi → 실패 / pobi,jk → 성공) (직접 정한 부분)
- [x] 같은 이름이 있으면 예외 (pobi,pobi → 실패 / "pobi, pobi" → 실패) (직접 정한 부분)
- [x] 5글자를 넘는 이름이 있으면 예외 (pobi,abcdef → 실패) (Name이 검증)
- [x] 참여자 이름들을 문자열 목록으로 바꾼다. (pobi,honux → ["pobi", "honux"])
- [x] 쉼표 사이나 끝에 빈 이름이 있으면 예외 (pobi,,jk → 실패 / pobi,jk, → 실패) (직접 정한 부분)

## Height
- [x] 1 이상으로 높이를 만들 수 있다. (1, 5 → 성공)
- [x] 1보다 작으면 예외 (0, -1 → 실패) (직접 정한 부분)
- [x] 높이 수를 알려 준다. (5 → 5)

## Point
> 기둥 하나. 왼쪽·오른쪽 가로 라인 여부를 가진다. 양쪽 동시 라인 금지 규칙이 붙어 포장 (Q13)
- [x] 왼쪽·오른쪽 가로 라인 여부로 기둥을 만든다. (false,true / true,false / false,false → 성공)
- [x] 양쪽에 가로 라인이 모두 있으면 예외 (true,true → 실패)
- [x] 왼쪽·오른쪽 가로 라인 여부를 알려 준다. (false,true → 왼쪽 없음, 오른쪽 있음)
- [x] 다음 기둥과 맞물리는지 알려 준다. (false,true 와 true,false → 맞물림 / false,true 와 false,false → 안 맞물림)
- [x] 다음 기둥을 만든다. 내 오른쪽 라인이 다음 기둥의 왼쪽 라인이 되고, 오른쪽 라인이 있으면 전략에 묻지 않고 비운다. (false,true + 항상 true 전략 → true,false / false,false + 항상 true 전략 → false,true)
- [x] 마지막 기둥을 만든다. 오른쪽 라인은 없다. (false,true → true,false / false,false → false,false)

## Line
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

## Ladder
- [x] 폭과 높이로 높이만큼 줄을 가진 사다리를 만든다. (폭 4, 높이 5, 항상 false 전략 → 줄 5개, 각 false,false,false)
- [x] 사다리를 줄마다 가로 라인 여부 목록으로 바꾼다. (폭 2, 높이 2, 항상 true 전략 → [[true], [true]])
- [x] 줄이 하나도 없으면 예외 ([] → 실패) (직접 정한 부분)
- [x] 줄마다 폭이 다르면 예외 ([true] 와 [true, false] → 실패) (직접 정한 부분)
- [x] 사다리 폭(기둥 수)을 알려 준다. (폭 4, 높이 2 → 4)

## LadderGame
> 참여자와 사다리를 묶는 루트 객체. Application은 이 객체에만 메시지를 보낸다. 출력용 LadderResult와 줄 하나를 담는 LineResult(record)도 이 묶음에서 만든다 (Q16)
- [x] 출력 자료에 참여자 이름 목록이 담긴다. (pobi,jk, 높이 2, 항상 true 전략 → names ["pobi", "jk"])
- [x] 출력 자료에 사다리의 가로 라인 여부가 담긴다. (pobi,jk, 높이 2, 항상 true 전략 → lines [[true], [true]])
- [x] 사다리 폭은 참여자 수를 따른다. (pobi,honux,jk, 높이 1, 항상 false 전략 → lines [[false, false]])
- [x] 이름 수와 사다리 폭이 다르면 예외 (pobi,honux,jk 와 폭 2 사다리 → 실패) (직접 정한 부분)

## UI / Application
- [ ] 참여할 사람 이름을 쉼표로 구분해 입력받는다. (실행 확인)
- [ ] 최대 사다리 높이를 입력받는다. 숫자가 아니면 다시 입력받는다. (실행 확인)
- [ ] RandomLineStrategy로 가로 라인을 랜덤하게 놓는다. (실행 확인)
- [ ] 참여자 이름을 6칸 오른쪽 정렬로 출력한다. (실행 확인)
- [ ] 사다리를 이름 폭에 맞춰 출력한다. 줄 앞은 4칸, 라인 있음 `|-----`, 없음 `|     `, 끝은 `|` (실행 확인)
- [ ] 잘못된 입력은 `[ERROR] 메시지`를 출력하고 다시 입력받는다. (실행 확인)
