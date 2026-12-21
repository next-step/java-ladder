package nextstep.ladder.domain;

import java.util.Arrays;
import java.util.List;

public class Prizes {

    private static final String DELIMITER = ",";

    private final List<Prize> prizes;

    public Prizes(String prizes) {
        this.prizes = toPrizes(prizes);
    }

    public int count() {
        return prizes.size();
    }

    public List<Prize> values() {
        return prizes;
    }

    public Prize prizeAt(int position) {
        return prizes.get(position);
    }

    private static List<Prize> toPrizes(String prizes) {
        return Arrays.stream(prizes.split(DELIMITER))
                .map(Prize::new)
                .toList();
    }
}
