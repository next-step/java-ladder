package nextstep.ladder.grid;

import java.util.Objects;

public class Player {

    private static final int MAX_LENGTH = 5;
    private static final String ALL = "all";

    private final String name;

    public Player(String name) {
        validateLength(name);
        validateNotAll(name);
        this.name = name;
    }

    private void validateLength(String name) {
        if (name.isBlank() || name.length() > MAX_LENGTH) {
            throw new RuntimeException("이름은 1~" + MAX_LENGTH + "글자여야 합니다.");
        }
    }

    private void validateNotAll(String name) {
        if (ALL.equals(name)) {
            throw new RuntimeException("이름으로 " + ALL + "은(는) 쓸 수 없습니다.");
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Player otherPlayer)) {
            return false;
        }
        return name.equals(otherPlayer.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
