package nextstep.ladder.domain;

import java.util.Arrays;
import java.util.List;

public class Prizes {

    private static final String DELIMITER = ",";
    private static final int KEEP_TRAILING_EMPTY = -1;

    private final List<Prize> prizes;

    public Prizes(String prizes) {
        this(toPrizes(prizes));
    }

    public Prizes(List<Prize> prizes) {
        this.prizes = List.copyOf(prizes);
    }

    private static List<Prize> toPrizes(String prizes) {
        return Arrays.stream(prizes.split(DELIMITER, KEEP_TRAILING_EMPTY))
                .map(Prize::new)
                .toList();
    }

    public int size() {
        return prizes.size();
    }

    public Prize prizeAt(int position) {
        return prizes.get(position);
    }

    public List<String> toStrings() {
        return prizes.stream()
                .map(Prize::toString)
                .toList();
    }
}
