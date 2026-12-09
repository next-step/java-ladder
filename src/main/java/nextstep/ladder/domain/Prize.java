package nextstep.ladder.domain;

public class Prize {

    private final String value;

    public Prize(String value) {
        validateNotBlank(value);
        this.value = value.trim();
    }

    private void validateNotBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("실행 결과는 비어 있을 수 없습니다.");
        }
    }

    public String value() {
        return value;
    }
}
