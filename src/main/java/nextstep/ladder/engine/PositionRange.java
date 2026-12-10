package nextstep.ladder.engine;

final class PositionRange {

    private static final int FIRST_POSITION = 0;

    private PositionRange() {
    }

    static void validate(int position, int width) {
        if (position < FIRST_POSITION || width <= position) {
            throw new RuntimeException("위치는 " + FIRST_POSITION + " 이상 " + width + " 미만이어야 합니다.");
        }
    }
}
