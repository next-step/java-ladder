package nextstep.ladder.engine;

import java.util.ArrayList;
import java.util.List;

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
        validatePosition(start);
        return arrivals.get(start);
    }

    private void validatePosition(int position) {
        if (position < 0 || width() <= position) {
            throw new RuntimeException("위치는 0 이상 " + width() + " 미만이어야 합니다.");
        }
    }

    @Override
    public List<List<Boolean>> toBridges() {
        return lineLadder.toBridges();
    }
}
