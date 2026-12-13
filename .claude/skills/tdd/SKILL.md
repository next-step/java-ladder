---
name: tdd
description: Use when the user types "tdd design", "tdd start", "tdd go", or "tdd go all". Drives this mission repo from requirement to working code — object graph, then a todo list, then test-first implementation one item at a time. Reads docs/requirement.md and docs/domain-rule.md.
---

# tdd

네 개의 명령. **모든 명령은 시작할 때 `docs/domain-rule.md` 를 먼저 읽고 그 규칙을 지킨다.**

규칙과 요구사항이 충돌하면 요구사항이 이긴다. 규칙을 어기기로 했다면 어디서 왜 어겼는지 한 줄로 밝힌다.

## tdd design

입력: `docs/requirement.md`, `docs/domain-rule.md`
출력: `docs/design.md`
코드는 쓰지 않는다.

Object Graph 를 설계한다.

- 객체마다 **이름 / 책임 한 줄 / 가진 것 / 할 수 있는 것** 을 적는다.
- 객체 사이 의존 방향을 화살표로 적는다. 순환이 있으면 설계가 틀린 것이니 고친다.
- **아무것도 의존하지 않는 객체부터** 순서를 매긴다. 이 순서가 `tdd start` 의 작성 순서이자 `tdd go` 의 구현 순서다.
- 요구사항에 없는 객체는 만들지 않는다. "나중에 필요할 것 같아서"는 이유가 아니다.
- 설계 중 요구사항이 모호하면 추측하지 말고 질문을 `docs/design.md` 끝에 모아 사용자에게 묻는다.

## tdd start

입력: `docs/requirement.md`, `docs/design.md`(있으면)
출력: `docs/todo.md`
코드는 쓰지 않는다.

구현할 기능 목록을 만든다.

- `##` 묶음은 `docs/design.md` 의 객체 순서를 따른다. 설계가 없으면 요구사항 순서를 따른다.
- 항목은 체크박스 한 줄. **행위로 쓴다** — "Name 클래스" 가 아니라 "이름은 5글자를 넘을 수 없다".
- 한 항목은 테스트 하나로 확인할 수 있는 크기여야 한다. 둘 이상이면 쪼갠다.
- 입출력은 마지막 묶음에 둔다. 도메인이 먼저 선다.

## tdd go

`docs/todo.md` 에서 **체크되지 않은 첫 항목 하나**를 구현한다.

1. **RED** — 그 항목을 확인하는 테스트를 먼저 쓴다. 테스트를 실행해 **실패하는 것을 눈으로 확인한다.** 기대한 이유로 실패하지 않으면 테스트가 틀린 것이다.
2. **GREEN** — 통과시키는 가장 작은 구현. 이 단계에서 앞서가지 않는다.
3. **REFACTOR** — `docs/domain-rule.md` 위반을 제거한다. 테스트가 green 인지 확인한다.
   이 저장소는 `nextstep/fp`·`nextstep/optional` 학습 테스트 6개가 받아온 그대로 실패한다(미완성 연습 문제).
   미션 범위가 아니므로 `./gradlew test --tests 'nextstep.ladder.*'` 로 확인한다.
4. `docs/todo.md` 의 해당 체크박스를 `[x]` 로 바꾼다.
5. 커밋한다. 메시지는 체크박스 문장을 그대로 쓰되 `feat:` / `refactor:` / `test:` 를 앞에 붙인다.

테스트 실행 결과를 보지 않고 다음 단계로 넘어가지 않는다. "통과할 것이다"는 확인이 아니다.

## tdd go all

`docs/todo.md` 의 `##` 묶음 하나를 끝까지 구현한다. 각 항목은 `tdd go` 와 동일한 절차를 거친다.

묶음이 끝나면 멈추고 보고한다.

- 구현한 항목 목록
- 전체 테스트 결과 (실행한 명령과 종료 코드)
- 규칙을 어긴 곳과 이유
- 다음 묶음 이름

사용자가 계속하라고 하기 전에 다음 묶음으로 넘어가지 않는다.
