---
name: commit
description: AngularJS commit conventions에 맞춰 git 커밋을 생성하는 스킬. 변경 사항을 분석해 type(feat/fix/docs/style/refactor/test/chore)을 정하고 커밋 메시지를 작성한 뒤 커밋한다. 사용자가 "커밋해줘", "commit", "/commit", "변경사항 커밋" 등으로 요청할 때 사용한다.
---

# AngularJS Commit Conventions 커밋 스킬

## 커밋 메시지 형식

```
<type>(<scope>): <subject>

<body>

<footer>
```

- 제목 줄(`<type>(<scope>): <subject>`)은 100자를 넘지 않는다.
- body와 footer는 선택 사항이다. 변경 이유나 이전 동작과의 차이를 설명할 내용이 있을 때만 작성한다.

### type (필수)

| type | 용도 |
|------|------|
| feat | 새로운 기능 추가 |
| fix | 버그 수정 |
| docs | 문서만 변경 (README, docs/ 등) |
| style | 코드 동작에 영향 없는 포맷팅, 세미콜론, 공백 등 |
| refactor | 기능 변경 없는 코드 구조 개선 |
| test | 테스트 추가·수정 (프로덕션 코드 변경 없음) |
| chore | 빌드, 설정, 도구 등 유지보수성 작업 (gradle, .gitignore 등) |

### scope (선택)

변경이 일어난 위치를 나타낸다. 이 프로젝트에서는 패키지명이나 도메인 개념을 사용한다 (예: `ladder`, `line`, `player`). 전체에 걸친 변경이면 생략하거나 `*`를 쓴다.

### subject (필수)

- 명령형 현재 시제로 작성한다 ("changed", "changes"가 아닌 "change").
- 첫 글자는 소문자로, 끝에 마침표(.)를 붙이지 않는다.
- 한국어로 작성하는 경우에도 "~추가", "~수정"처럼 간결한 서술형을 사용한다.

### body (선택)

- 무엇을, 왜 변경했는지 설명한다 (어떻게는 코드가 보여준다).
- 명령형 현재 시제로 작성한다.
- 이전 동작과 달라진 점이 있으면 비교해서 설명한다.

### footer (선택)

- Breaking change가 있으면 `BREAKING CHANGE:`로 시작하는 설명을 적는다.
- 관련 이슈를 닫을 때는 `Closes #123` 형식을 사용한다.

## 실행 절차

1. 변경 사항을 파악한다.
   - `git status`와 `git diff`(staged가 있으면 `git diff --cached`도)로 변경 내용을 확인한다.
   - `git log --oneline -5`로 최근 커밋 메시지 스타일(언어, scope 사용 여부)을 참고한다.
2. 변경 내용을 분석해 type과 scope를 결정한다.
   - 서로 다른 type의 변경이 섞여 있으면(예: feat + refactor), 논리적 단위로 나눠서 각각 커밋할 것을 제안하고 사용자 의사를 확인한다.
3. 커밋 메시지를 작성하고 커밋한다.
   - staged 파일이 있으면 staged 파일만 커밋한다.
   - staged 파일이 없으면 변경된 파일을 커밋 단위에 맞게 `git add` 후 커밋한다.
   - 요구사항 외 파일(빌드 산출물, IDE 설정 등)은 커밋에 포함하지 않는다.
4. 커밋 후 `git log -1`로 결과를 확인하고 사용자에게 커밋 메시지를 보여준다.

## 예시

```
feat(ladder): 사다리 생성 기능 추가

높이와 참가자 수를 받아 무작위 가로줄을 가진 사다리를 생성한다.
가로줄이 연속으로 겹치지 않도록 이전 지점을 검사한다.
```

```
test(line): 가로줄 연속 생성 방지 테스트 추가
```

```
chore: gradle wrapper 8.x로 업그레이드
```

## 규칙

- 커밋은 논리적으로 하나의 변경 단위만 담는다.
- push는 사용자가 명시적으로 요청할 때만 수행한다.
- 커밋 메시지에 Claude 관련 서명이나 Co-Authored-By를 추가하지 않는다 (넥스트스텝 미션 리뷰용 저장소).