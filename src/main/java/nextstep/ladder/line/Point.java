package nextstep.ladder.line;

import nextstep.ladder.engine.BridgeStrategy;

import java.util.Objects;

public class Point {

    private final Direction direction;

    public Point(boolean left, boolean right) {
        this(Direction.of(left, right));
    }

    public Point(Direction direction) {
        this.direction = direction;
    }

    public boolean hasLeft() {
        return direction == Direction.LEFT;
    }

    public boolean hasRight() {
        return direction == Direction.RIGHT;
    }

    public boolean matchesNext(Point next) {
        return hasRight() == next.hasLeft();
    }

    public Point next(BridgeStrategy bridgeStrategy) {
        return new Point(hasRight(), canDrawNext(bridgeStrategy));
    }

    private boolean canDrawNext(BridgeStrategy bridgeStrategy) {
        if (hasRight()) {
            return false;
        }
        return bridgeStrategy.canDraw();
    }

    public Point last() {
        return new Point(hasRight(), false);
    }

    public int move(int position) {
        return direction.move(position);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Point otherPoint)) {
            return false;
        }
        return direction == otherPoint.direction;
    }

    @Override
    public int hashCode() {
        return Objects.hash(direction);
    }
}
