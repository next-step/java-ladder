package nextstep.ladder.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ArrivalLadder implements Ladder {

    private final LineLadder lineLadder;
    private final List<Integer> arrivals;

    public ArrivalLadder(int width, Height height, LineStrategy lineStrategy) {
        this(new LineLadder(width, height, lineStrategy));
    }

    public ArrivalLadder(List<Line> lines) {
        this(new LineLadder(lines));
    }

    public ArrivalLadder(LineLadder lineLadder) {
        this.lineLadder = lineLadder;
        this.arrivals = toArrivals(lineLadder);
    }

    private static List<Integer> toArrivals(LineLadder lineLadder) {
        List<Integer> arrivals = new ArrayList<>();
        for (int start = 0; start < lineLadder.width(); start++) {
            arrivals.add(lineLadder.move(start));
        }
        return List.copyOf(arrivals);
    }

    @Override
    public int width() {
        return lineLadder.width();
    }

    @Override
    public int move(int start) {
        PositionRange.validate(start, width());
        return arrivals.get(start);
    }

    @Override
    public List<List<Boolean>> toBridges() {
        return lineLadder.toBridges();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalLadder otherLadder)) {
            return false;
        }
        return lineLadder.equals(otherLadder.lineLadder);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lineLadder);
    }
}
