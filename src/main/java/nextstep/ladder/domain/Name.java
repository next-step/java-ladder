package nextstep.ladder.domain;

public class Name {

    private static final int MAX_LENGTH = 5;

    private final String value;

    public Name(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("이름은 비어 있을 수 없다");
        }
        String name = value.strip();
        if (name.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("이름은 " + MAX_LENGTH + "글자를 넘을 수 없다: " + name);
        }
        this.value = name;
    }

    public String value() {
        return value;
    }
}
