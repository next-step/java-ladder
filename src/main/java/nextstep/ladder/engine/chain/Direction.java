package nextstep.ladder.engine.chain;

import java.util.function.BooleanSupplier;

public enum Direction {

    LEFT(-1),
    RIGHT(1),
    STRAIGHT(0);

    private final int offset;

    Direction(int offset) {
        this.offset = offset;
    }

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

    public int move(int position) {
        return position + offset;
    }

    private static Direction of(BooleanSupplier generator) {
        if (generator.getAsBoolean()) {
            return RIGHT;
        }
        return STRAIGHT;
    }
}
