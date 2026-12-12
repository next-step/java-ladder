package nextstep.ladder.domain;

public record Direction(boolean left, boolean right) {

    public Direction {
        if (left && right) {
            throw new IllegalArgumentException("좌우로 동시에 갈 수 없다");
        }
    }
}
