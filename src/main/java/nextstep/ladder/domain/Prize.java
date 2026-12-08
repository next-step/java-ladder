package nextstep.ladder.domain;

import java.util.Objects;

public class Prize {

    private static final int MAX_LENGTH = 5;

    private final String prize;

    public Prize(String prize) {
        validateBlank(prize);
        String strippedPrize = prize.strip();
        validateLength(strippedPrize);
        this.prize = strippedPrize;
    }

    private void validateBlank(String prize) {
        if (prize == null || prize.isBlank()) {
            throw new RuntimeException("실행 결과는 비어 있을 수 없습니다.");
        }
    }

    private void validateLength(String prize) {
        if (prize.length() > MAX_LENGTH) {
            throw new RuntimeException("실행 결과는 " + MAX_LENGTH + "글자를 넘을 수 없습니다.");
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Prize otherPrize)) {
            return false;
        }
        return prize.equals(otherPrize.prize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prize);
    }

    @Override
    public String toString() {
        return prize;
    }
}
