package nextstep.ladder.domain;

public class Point {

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
}
