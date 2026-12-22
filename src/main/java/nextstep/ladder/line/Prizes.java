package nextstep.ladder.line;

import java.util.List;

public class Prizes {

    private final List<Prize> prizes;

    public Prizes(List<String> prizes) {
        this.prizes = toPrizes(prizes);
    }

    private static List<Prize> toPrizes(List<String> prizes) {
        return prizes.stream()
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
