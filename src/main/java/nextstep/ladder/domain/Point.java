package nextstep.ladder.domain;

import java.util.Objects;

public class Point {

    private static final int STEP = 1;

    private final boolean left;
    private final boolean right;

    public Point(boolean left, boolean right) {
        validateNotBothSides(left, right);
        this.left = left;
        this.right = right;
    }

    private void validateNotBothSides(boolean left, boolean right) {
        if (left && right) {
            throw new RuntimeException("한 기둥에 왼쪽과 오른쪽 가로 라인이 함께 있을 수 없습니다.");
        }
    }

    public boolean hasLeft() {
        return left;
    }

    public boolean hasRight() {
        return right;
    }

    public boolean matchesNext(Point next) {
        return right == next.left;
    }

    public Point next(LineStrategy lineStrategy) {
        return new Point(right, canDrawNext(lineStrategy));
    }

    private boolean canDrawNext(LineStrategy lineStrategy) {
        if (right) {
            return false;
        }
        return lineStrategy.canDraw();
    }

    public Point last() {
        return new Point(right, false);
    }

    public int move(int position) {
        if (left) {
            return position - STEP;
        }
        if (right) {
            return position + STEP;
        }
        return position;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Point otherPoint)) {
            return false;
        }
        return left == otherPoint.left && right == otherPoint.right;
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right);
    }
}
