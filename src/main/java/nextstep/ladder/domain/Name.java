package nextstep.ladder.domain;

public record Name(String value) {

    private static final int MAX_LENGTH = 5;

    public Name {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("이름은 비어 있을 수 없다");
        }
        value = value.strip();
        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("이름은 " + MAX_LENGTH + "글자를 넘을 수 없다: " + value);
        }
    }
}
