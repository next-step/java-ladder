package nextstep.ladder.bitengine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RungRow {

    private static final int MAXIMUM_GAP_COUNT = Long.SIZE;

    private final long rungs;
    private final int gapCount;

    public RungRow(List<Boolean> points) {
        this(toRungs(points), points.size());
    }

    public RungRow(long rungs, int gapCount) {
        validateGapCount(gapCount);
        validateInRange(rungs, gapCount);
        validateNoOverlap(rungs);
        this.rungs = rungs;
        this.gapCount = gapCount;
    }

    private static long toRungs(List<Boolean> points) {
        long rungs = 0L;
        for (int gap = 0; gap < points.size(); gap++) {
            rungs |= rungBit(points, gap);
        }
        return rungs;
    }

    private static long rungBit(List<Boolean> points, int gap) {
        if (points.get(gap)) {
            return 1L << gap;
        }
        return 0L;
    }

    private static void validateGapCount(int gapCount) {
        if (gapCount > MAXIMUM_GAP_COUNT) {
            throw new IllegalArgumentException(
                    "비트 엔진은 참여자를 최대 " + (MAXIMUM_GAP_COUNT + 1) + "명까지 지원합니다.");
        }
    }

    private static void validateInRange(long rungs, int gapCount) {
        if ((rungs & ~rungMask(gapCount)) != 0) {
            throw new IllegalArgumentException("가로대 개수는 참여자 수보다 1 작아야 합니다.");
        }
    }

    private static void validateNoOverlap(long rungs) {
        if ((rungs & (rungs >>> 1)) != 0) {
            throw new IllegalArgumentException("가로 라인은 연속으로 겹칠 수 없습니다.");
        }
    }

    private static long rungMask(int gapCount) {
        if (gapCount >= MAXIMUM_GAP_COUNT) {
            return -1L;
        }
        return (1L << gapCount) - 1;
    }

    public int move(int position) {
        if (position > 0 && hasRung(position - 1)) {
            return position - 1;
        }
        if (position < gapCount && hasRung(position)) {
            return position + 1;
        }
        return position;
    }

    private boolean hasRung(int gap) {
        return (rungs & (1L << gap)) != 0;
    }

    public int gapCount() {
        return gapCount;
    }

    public List<Boolean> points() {
        List<Boolean> points = new ArrayList<>();
        for (int gap = 0; gap < gapCount; gap++) {
            points.add(hasRung(gap));
        }
        return points;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        RungRow rungRow = (RungRow) other;
        return rungs == rungRow.rungs && gapCount == rungRow.gapCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rungs, gapCount);
    }
}