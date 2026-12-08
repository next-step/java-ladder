package ladder.domain;

public class Name {

	private static final int MAX_LENGTH = 5;

	private final String value;

	public Name(String value) {
		if (value.isBlank()) {
			throw new IllegalArgumentException("이름은 비어 있을 수 없습니다.");
		}
		if (value.length() > MAX_LENGTH) {
			throw new IllegalArgumentException("이름은 최대 5글자입니다.");
		}
		this.value = value;
	}

	public String getValue() {
		return value;
	}
}
