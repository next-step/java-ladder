package nextstep.ladder.enginecore;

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

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Prize prize = (Prize) other;
        return value.equals(prize.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
