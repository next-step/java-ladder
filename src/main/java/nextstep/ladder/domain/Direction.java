package nextstep.ladder.domain;

import java.util.function.BooleanSupplier;

public record Direction(boolean left, boolean right) {

    public Direction {
        if (left && right) {
            throw new IllegalArgumentException("좌우로 동시에 갈 수 없다");
        }
    }

    public static Direction first(BooleanSupplier generator) {
        return new Direction(false, generator.getAsBoolean());
    }

    public Direction next(BooleanSupplier generator) {
        if (right) {
            return new Direction(true, false);
        }
        return new Direction(false, generator.getAsBoolean());
    }

    public Direction last() {
        return new Direction(right, false);
    }
}
