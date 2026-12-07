package nextstep.ladder.domain;

public class Height {

    private static final int MIN_HEIGHT = 1;

    private final int height;

    public Height(int height) {
        validateHeight(height);
        this.height = height;
    }

    private void validateHeight(int height) {
        if (height < MIN_HEIGHT) {
            throw new RuntimeException("사다리 높이는 " + MIN_HEIGHT + " 이상이어야 합니다.");
        }
    }

    public int count() {
        return height;
    }
}
