package nextstep.ladder.domain;

import java.util.function.BooleanSupplier;

public enum Direction {

    LEFT,
    RIGHT,
    STRAIGHT;

    public static Direction first(BooleanSupplier generator) {
        return of(generator);
    }

    public Direction next(BooleanSupplier generator) {
        if (this == RIGHT) {
            return LEFT;
        }
        return of(generator);
    }

    public Direction last() {
        if (this == RIGHT) {
            return LEFT;
        }
        return STRAIGHT;
    }

    public boolean isRight() {
        return this == RIGHT;
    }

    private static Direction of(BooleanSupplier generator) {
        if (generator.getAsBoolean()) {
            return RIGHT;
        }
        return STRAIGHT;
    }
}
