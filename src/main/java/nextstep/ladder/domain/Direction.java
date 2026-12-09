package nextstep.ladder.domain;

public enum Direction {

    LEFT(-1),
    RIGHT(1),
    DOWN(0);

    private final int step;

    Direction(int step) {
        this.step = step;
    }

    public static Direction of(boolean left, boolean right) {
        validateNotBothSides(left, right);
        if (left) {
            return LEFT;
        }
        if (right) {
            return RIGHT;
        }
        return DOWN;
    }

    private static void validateNotBothSides(boolean left, boolean right) {
        if (left && right) {
            throw new RuntimeException("한 기둥에 왼쪽과 오른쪽 가로 라인이 함께 있을 수 없습니다.");
        }
    }

    public int move(int position) {
        return position + step;
    }
}
