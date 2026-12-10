# 규칙 적용 검토 (domain-rule.md · test-rule.md)

step1 당시 코드에서 규칙이 적용되지 않은 부분의 수정안. 적용 전 검토용 기록.

> **이후 변경**: 이 문서의 코드 예시에 등장하는 정적 팩토리(Line.of, Ladder.of 등)는
> step2에서 "생성 통제 목적일 때만 정적 팩토리를 쓴다"는 규칙 강화에 따라
> 모두 오버로드 생성자로 전환되었다. 검토 당시의 판단 과정 기록으로 남긴다.

---

## 1. Height가 높이만큼 Line을 생성하도록 메시지를 보낸다

**근거 규칙**: 객체의 값을 꺼내지 말고 메시지를 보낸다 (domain-rule)

높이만큼 반복하는 책임의 주인은 Height다. 무엇을 만들지(Line 생성법)는 Supplier로 받으므로
Height는 "몇 번"만 알고 "어떻게"는 모른다. 제네릭은 사용처가 한 곳뿐이라 쓰지 않는다 (YAGNI).

**Before** — Ladder가 Height의 값을 꺼내 바깥에서 반복을 제어

```java
// Ladder.java
public static Ladder of(Height height, int participantCount, LineGenerator lineGenerator) {
    List<Line> lines = Stream.generate(() -> Line.of(participantCount, lineGenerator))
            .limit(height.value())          // 값을 꺼냄
            .toList();
    return new Ladder(lines);
}

// Height.java
public int value() {
    return value;
}
```

**After** — Height에 생성을 요청

```java
// Ladder.java
public static Ladder of(Height height, Participants participants, LineGenerator lineGenerator) {
    return new Ladder(height.generateLines(() -> Line.of(participants.count(), lineGenerator)));
}

// Height.java — value()는 사용처가 없어지므로 삭제
public List<Line> generateLines(Supplier<Line> lineSupplier) {
    return Stream.generate(lineSupplier)
            .limit(value)
            .toList();
}
```

- HeightTest의 `value()` 기반 테스트는 `generateLines` 행위 테스트로 교체한다.

---

## 2. Controller가 값을 나르지 않고 객체를 전달한다

**근거 규칙**: 객체의 값을 꺼내지 말고 메시지를 보낸다 / 원시 타입으로 노출하지 말고 도메인 타입으로 (domain-rule)

**Before** — Controller(UI 계층)가 도메인에서 값을 꺼내 다른 도메인에 전달

```java
// LadderController.java
Ladder ladder = Ladder.of(height, participants.count(), lineGenerator);
```

**After** — 객체 자체를 전달, 협력은 도메인 내부에서

```java
// LadderController.java
Ladder ladder = Ladder.of(height, participants, lineGenerator);

// Ladder.java — 값을 꺼내지 않고 객체를 그대로 전달
return new Ladder(height.generateLines(() -> Line.of(participants, lineGenerator)));

// Line.java — 부생성자 오버로드 추가, 변환 후 기존 부생성자에 위임
public static Line of(Participants participants, LineGenerator lineGenerator) {
    return of(participants.count(), lineGenerator);
}
```

- `Ladder.of`의 시그니처가 전부 도메인 타입이 된다 (1번 After 참고).
- `Line.of(int, ...)` 오버로드는 유지한다 — 테스트 fixture를 가볍게 유지하기 위한 경로
  (test-rule: "fixture를 간단하게 하기 위해 프로덕션 부생성자 추가 가능").
- `participants.count()` 호출은 `Line.of(Participants, ...)` 내부로 격리되며,
  이는 부생성자의 "입력 변환" 책임에 해당하므로 값 꺼내기 규칙과 충돌하지 않는다.

---

## 3. 가변인자 부생성자로 테스트 fixture를 간단하게

**근거 규칙**: 가변인자를 받는 부생성자도 고려한다 (domain-rule) /
Test fixture를 부생성자를 통해 간단하게 작성한다. 이를 위해 프로덕션 부생성자 추가 가능 (test-rule)

**Before**

```java
// 프로덕션: 주생성자만 존재
new Line(List.of(true, false, true))
new Ladder(List.of(expectedLine, expectedLine, expectedLine))
new Participants(List.of(new Name("pobi"), new Name("honux")))
```

**After** — this()로 주생성자를 경유하는 가변인자 부생성자 추가 (검증은 주생성자가 보장)

```java
// Line.java
public Line(Boolean... points) {
    this(List.of(points));
}

// Ladder.java
public Ladder(Line... lines) {
    this(List.of(lines));
}

// Participants.java
public Participants(Name... names) {
    this(List.of(names));
}

// 테스트에서
new Line(true, false, true)
new Ladder(expectedLine, expectedLine, expectedLine)
new Participants(new Name("pobi"), new Name("honux"))
```

---

## 4. 허용되는 최소 경계 테스트 추가

**근거 규칙**: 엣지 케이스를 모두 작성하고 경계값을 반드시 포함한다 (test-rule)

실패 경계(0명, 1명, 높이 0)는 있지만 **허용되는 쪽 경계** 테스트가 없다.

**Before** → **After** (추가되는 테스트)

| 테스트 | Before | After 추가 |
|---|---|---|
| HeightTest | 0, -1 예외만 검증 | 최소 높이 1 생성 허용 검증 |
| ParticipantsTest | 1명 예외만 검증 | 최소 인원 2명 생성 허용 검증 |
| LineTest | 참여자 4명 케이스만 | 최소 참여자 2명 → 지점 1개 생성 검증 |

```java
// 예: HeightTest
@Test
@DisplayName("최소 높이 1로 생성할 수 있다")
void createWithMinimumValue() {
    assertThatCode(() -> new Height(1)).doesNotThrowAnyException();
}
```

---

## 5. 의미가 드러나는 테스트 데이터로 교체

**근거 규칙**: 테스트 데이터는 데이터가 의미하는 바가 드러나도록 구현한다 (test-rule)

**Before**

```java
// NameTest — 왜 실패하는 값인지 데이터만 보고 알기 어렵다
assertThatIllegalArgumentException().isThrownBy(() -> new Name("honux2"));
```

**After**

```java
assertThatIllegalArgumentException().isThrownBy(() -> new Name("여섯글자이름"));
```

---

## 규칙 문서 추가 수정 고려

위 수정을 적용하면서 함께 반영을 고려할 규칙 문서 변경.

### domain-rule.md

- "객체의 값을 꺼내지 말고 메시지를 보낸다" 하위에 판단 기준 보강 고려:
    - **다른 객체에 넘기기 위해 값을 꺼내 나르는 코드(특히 UI·Controller 계층)는 객체 자체를 전달하는 것으로 대체한다.** (2번의 근거를 명문화)
    - **내부 필드를 그대로 노출하는 단순 getter는 지양하되, count()처럼 내부 구조를 숨기고 도메인 질문에 답하는 질의 메서드는 메시지로 보고 허용한다.** (Line.of(Participants, ...) 내부의 count() 호출은 위반이 아니다)

### test-rule.md

- 이미 반영된 "경계값 반드시 포함"에 한 줄 보강 고려:
    - **실패하는 경계(최솟값-1)와 허용되는 경계(최솟값)를 쌍으로 작성한다.** (4번에서 누락됐던 패턴의 재발 방지)
