package nextstep.ladder.domain;

import java.util.List;
import java.util.function.BooleanSupplier;

public class Ladder {

    private final Lines lines;

    public Ladder(String names, int height, BooleanSupplier generator) {
        this(new Players(names), new Height(height), generator);
    }

    public Ladder(Players players, Height height, BooleanSupplier generator) {
        this.lines = new Lines(players.count(), height, generator);
    }

    public List<Line> lines() {
        return lines.values();
    }

    public int ride(int start) {
        return lines.ride(start);
    }
}
