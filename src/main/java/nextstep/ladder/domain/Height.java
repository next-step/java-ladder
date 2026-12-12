package nextstep.ladder.domain;

public class Height {

    private static final int MIN = 1;

    private final int value;

    public Height(int value) {
        if (value < MIN) {
            throw new IllegalArgumentException("사다리 높이는 " + MIN + " 이상이어야 한다: " + value);
        }
        this.value = value;
    }

    public int value() {
        return value;
    }
}
