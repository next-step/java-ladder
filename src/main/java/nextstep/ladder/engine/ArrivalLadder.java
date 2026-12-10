package nextstep.ladder.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ArrivalLadder implements Ladder {

    private final List<Integer> arrivals;
    private final List<List<Boolean>> bridges;

    public ArrivalLadder(Ladder ladder) {
        this.arrivals = toArrivals(ladder);
        this.bridges = ladder.toBridges();
    }

    private static List<Integer> toArrivals(Ladder ladder) {
        List<Integer> arrivals = new ArrayList<>();
        for (int start = 0; start < ladder.width(); start++) {
            arrivals.add(ladder.move(start));
        }
        return List.copyOf(arrivals);
    }

    @Override
    public int width() {
        return arrivals.size();
    }

    @Override
    public int move(int start) {
        PositionRange.validate(start, width());
        return arrivals.get(start);
    }

    @Override
    public List<List<Boolean>> toBridges() {
        return bridges;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalLadder otherLadder)) {
            return false;
        }
        return bridges.equals(otherLadder.bridges);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bridges);
    }
}
