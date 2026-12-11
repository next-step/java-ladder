package nextstep.ladder.enginecore;

public class Position {

    private final int value;

    public Position(int value) {
        validateNotNegative(value);
        this.value = value;
    }

    private void validateNotNegative(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("위치는 음수가 될 수 없습니다.");
        }
    }

    public Position left() {
        return new Position(value - 1);
    }

    public Position right() {
        return new Position(value + 1);
    }

    public int value() {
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
        Position position = (Position) other;
        return value == position.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}