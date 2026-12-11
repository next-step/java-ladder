package nextstep.ladder.enginecore;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Prizes {

    private static final String PRIZE_DELIMITER = ",";

    private final List<Prize> prizes;

    public Prizes(String commaSeparatedPrizes) {
        this(Arrays.stream(commaSeparatedPrizes.split(PRIZE_DELIMITER))
                .map(Prize::new)
                .toList());
    }

    public Prizes(Prize... prizes) {
        this(List.of(prizes));
    }

    public Prizes(List<Prize> prizes) {
        this.prizes = List.copyOf(prizes);
    }

    public Prize prizeAt(Position position) {
        return prizes.get(position.value());
    }

    public int count() {
        return prizes.size();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Prizes otherPrizes = (Prizes) other;
        return prizes.equals(otherPrizes.prizes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prizes);
    }
}
