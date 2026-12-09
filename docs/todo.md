# Todo

도메인 객체만 대상으로 한다. 입력과 출력(`view`, `main`)은 테스트하지 않는다.

## PersonName
- [x] 1~5글자 이름으로 만들 수 있다
- [x] 5글자를 넘는 이름은 만들 수 없다
- [x] 빈 이름은 만들 수 없다
- [x] 이름을 canvas에 그린다 (`draw`)

## PersonNames
- [x] 이름 목록으로 만들 수 있다
- [x] 쉼표로 구분된 문자열로 만들 수 있다 (부생성자)
- [x] 문자열 속 이름이 5글자를 넘으면 만들 수 없다
- [x] 이름들을 순서대로 canvas에 그리고 줄을 끝낸다 (`draw`)

## Height
- [x] 1 이상의 값으로 만들 수 있다
- [x] 1 미만의 값은 만들 수 없다
- [x] 숫자 문자열로 만들 수 있다 (부생성자)
- [x] 숫자가 아닌 문자열은 만들 수 없다
- [x] 높이만큼 반복해 값을 만든다 (`copies`)

## Rung
- [x] 연결과 비연결 두 가지 상수가 있다 (캐싱, 생성자는 private)
- [x] 연결이면 canvas에 연결을 그린다 (`draw`)
- [x] 비연결이면 canvas에 비연결을 그린다 (`draw`)
- [x] 연결 다음 Rung은 비연결이다 (`next`)
- [ ] 비연결 다음 Rung은 strategy가 정한다 (`next`)

## RungStrategy
- [ ] 고정 strategy는 정해진 Rung을 돌려준다 (테스트용 구현)
- [ ] 무작위 strategy는 연결 또는 비연결 Rung을 돌려준다

## Line
- [ ] Rung 목록으로 만들 수 있다
- [ ] 연결된 Rung이 연속되면 만들 수 없다
- [ ] 폭과 strategy로 만들 수 있다 (부생성자)
- [ ] 폭과 strategy로 만든 Line은 연결이 연속되지 않는다
- [ ] 줄을 시작하고 Rung들을 그리고 줄을 끝낸다 (`draw`)

## Lines
- [ ] Line 목록으로 만들 수 있다
- [ ] 높이와 Line 공급으로 만들 수 있다 (부생성자)
- [ ] 높이만큼의 Line을 순서대로 그린다 (`draw`)

## PersonNames와 Line
- [ ] 인원 수에 맞는 폭의 Line을 만든다 (`line`)

## Ladder
- [ ] 이름 목록과 Lines로 만들 수 있다
- [ ] 이름 목록, 높이, strategy로 만들 수 있다 (부생성자)
- [ ] 이름 줄을 그린 뒤 사다리 줄들을 그린다 (`draw`)
