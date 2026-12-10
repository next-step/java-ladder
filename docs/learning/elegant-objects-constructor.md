# 엘레강트 오브젝트 1.3 "생성자에 코드를 넣지 마세요" 적용 실험

리뷰 피드백 과제: EO 1.3 규칙을 적용해 구현해 보고 현재 코드와 비교한다.

> **이후 변경 (step2)**: 이 문서의 "판단 1 — 정적 팩토리 유지" 결론은 이후
> "정적 팩토리 남용" 리뷰 피드백을 받아 뒤집혔다. 현재 코드는 생성 통제 목적이 아닌
> 정적 팩토리(of, from)를 모두 오버로드 생성자로 전환한 상태다 (domain-rule 개정 참고).
> lazy 생성을 채택하지 않는다는 결론(판단 2·3)은 그대로 유효하다.

## EO 1.3의 주장 요약

- 생성자는 **인자를 필드에 할당하는 것 외에 아무 일도 하지 않는다.** (변환·계산·검증 전부 금지)
- 객체 생성은 "준비"가 아니라 "캡슐화"다. 일은 객체를 **사용할 때** 일어나야 한다 (lazy).
- 변환이 필요하면 부생성자가 `this(...)` 호출식 안에서 처리하고, 주생성자는 그대로 담는다.
- (연관 규칙 EO 3.2 "정적 메서드를 쓰지 마세요") 정적 팩토리 대신 오버로드 부생성자를 쓴다.
  정적 메서드는 다형성(오버라이드·데코레이트·목 교체)에 참여하지 못하는 절차지향 잔재로 본다.

## EO 1.3을 엄격 적용한 구현

### Ladder — 정적 팩토리 of()를 부생성자로

EO 1.3이 부생성자에 허용/금지하는 기준은 this() 안이냐가 아니라 **"일을 하느냐, 객체 조립만 하느냐"**다.

```java
// EO가 금지하는 모양 — this() 인자에서 계산이 '실행'됨 (parseInt가 생성 시점에 수행)
Cash(String dollars) { this(Integer.parseInt(dollars)); }

// EO가 허용하는 모양 — 객체를 감싸기만 함. 파싱은 사용 시점(intValue 호출)으로 지연
Cash(String dollars) { this(new StringAsInteger(dollars)); }
```

이 기준을 적용하면 `this(height.generateLines(...))`도 생성 시점에 List를 만들어내는
"일"이므로 **엄격한 EO 기준으로는 여전히 위반**이다. 순혈 EO 버전은 lazy 조립이어야 한다:

```java
public final class Ladder {

    private final List<Line> lines;

    public Ladder(List<Line> lines) {
        this.lines = lines;                       // 할당만. copyOf도 "코드"이므로 제거
    }

    // 순혈 EO: 객체 조립만. Line 생성은 lines에 처음 접근할 때 일어난다
    public Ladder(Height height, Participants participants, LineGenerator lineGenerator) {
        this(new GeneratedLines(height, participants, lineGenerator));
    }
}

// List<Line>을 구현하는 lazy 객체 — 접근 시점에 생성
final class GeneratedLines implements List<Line> { ... }
```

**그러나 이 도메인에서는 lazy 생성이 정확성을 깨뜨린다.** LineGenerator는 무작위이므로
메모이제이션 없이는 접근할 때마다 다른 사다리가 나온다(출력한 사다리 ≠ 결과 계산에 쓰는
사다리). 막으려면 lazy 객체에 캐싱을 넣어야 하는데, 그 순간 가변 상태가 들어와
생성자를 비워서 얻은 단순함을 반납한다. 사다리는 **생성 시점에 무작위성이 한 번
소비되고 고정되어야 하는 스냅샷**이라, eager 생성은 우연이 아니라 요구사항이다.

### Name — 검증·trim을 사용 시점으로 (lazy)

```java
public final class Name {

    private final String raw;

    public Name(String raw) {
        this.raw = raw;                           // 검증도 trim도 하지 않는다
    }

    public String value() {                       // 사용할 때 일한다
        String trimmed = raw.trim();
        if (trimmed.isEmpty() || trimmed.length() > MAXIMUM_LENGTH) {
            throw new IllegalArgumentException("이름은 1~5글자여야 합니다.");
        }
        return trimmed;
    }
}
```

### Line — 겹침 검증을 별도 객체(데코레이터)로

```java
public final class Line {
    public Line(List<Boolean> points) {
        this.points = points;                     // 검증 없음
    }
}

// 검증이 필요한 곳에서 감싼다
public final class ValidatedLine {
    private final Line origin;
    public List<Boolean> points() {
        // 사용 시점에 겹침 검증 후 origin.points() 반환
    }
}
```

## 현재 코드와 비교

| 관점 | 현재 코드 | EO 엄격 적용 |
|---|---|---|
| 생성 로직(Line 만들기)의 위치 | 주생성자 밖 — 정적 팩토리 `of()` | 주생성자 밖 — 부생성자 + `this(표현식)` |
| 정적 팩토리 | 허용 (`of`, `from`) | 금지(EO 3.2), 오버로드 생성자로 대체 |
| 유효성 검증 | **주생성자에서 즉시** (fail-fast) | 생성자에서 제거, **사용 시점에** (fail-slow) 또는 데코레이터 |
| 방어적 복사 `List.copyOf` | 주생성자에서 수행 | 생성자는 할당만 (불변성 보장 약화) |
| 잘못된 객체의 존재 | 생성 자체가 불가능 | 생성은 되고, 사용할 때 터짐 |

### 같은 지점

핵심 직관 — **"무거운 생성 로직은 생성자에 넣지 않는다"** — 은 이미 현재 코드에 구현되어 있다.
`Ladder`/`Line`/`Participants`의 주생성자는 담기만 하고, Line 생성·문자열 파싱 같은 로직은
부생성자(정적 팩토리)가 담당한다. EO의 부생성자와 우리의 정적 팩토리는 역할이 같고,
표기만 다르다 (`new Ladder(height, ...)` vs `Ladder.of(height, ...)`).

### 다른 지점과 판단

**1. 정적 팩토리 vs 오버로드 부생성자** — 취향 차이에 가깝다.
EO는 "정적 메서드는 객체지향이 아니다"라며 금지하지만, Effective Java(아이템 1)는 반대로
이름을 가질 수 있다는 이유로 정적 팩토리를 권한다. 우리 domain-rule은 둘 다 "부생성자"로
묶어 허용하며, 이미 `this()` 경유 규칙으로 EO가 걱정하는 문제(검증 우회)를 막고 있다.
→ **현재 코드 유지.** 다만 `of`가 이름값을 못 하는 경우(단순 위임뿐)라면 부생성자로 바꿔도 무방.

**2. 검증을 생성자에서 제거 (lazy 검증)** — 채택하지 않는다.
- domain-rule "유효성 검증은 주생성자에서만 수행한다. 어떤 생성 경로로 만들어져도
  불변식이 보장되게 하기 위함"과 정면 충돌한다.
- fail-slow는 잘못된 값이 입력된 지점과 터지는 지점이 멀어져 디버깅 비용이 커진다.
  `Name("여섯글자이름")`이 생성은 되고 출력 직전에 터지는 상황은 원하는 바가 아니다.
- EO가 lazy를 요구하는 주된 이유는 성능(생성 비용 지연)인데, 이 도메인의 검증은
  길이 비교 수준이라 지연으로 얻는 것이 없다.

**3. List.copyOf 제거** — 채택하지 않는다. 불변 객체 규칙(domain-rule)이 우선한다.

## 결론

EO 1.3에서 가져갈 본질은 "생성자는 가볍게, 생성 로직은 부생성자로"이며 이는 이미 적용되어 있다.
엄격한 적용(사용 시점까지 지연)은 두 가지 이유로 채택하지 않는다.

1. **검증·방어적 복사의 지연** — fail-fast와 불변식 보장이라는 우리 규칙과 충돌한다.
   검증은 "일(computation)"이 아니라 "그 객체가 존재할 수 있는가에 대한 선언"으로 본다.
2. **Line 생성의 지연** — 무작위성이 있는 이 도메인에서는 접근 시마다 사다리가 달라지는
   정합성 문제를 만들고, 막으려면 캐싱(가변 상태)이 필요해 오히려 복잡해진다.
   사다리는 생성 시점에 고정되는 스냅샷이어야 한다.