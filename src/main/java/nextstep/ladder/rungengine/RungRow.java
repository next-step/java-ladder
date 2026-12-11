package nextstep.ladder.rungengine;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.IntStream;
import nextstep.ladder.enginecore.Position;
import nextstep.ladder.enginecore.RowRule;
import nextstep.ladder.enginecore.RowShape;

public class RungRow {

    private final int width;
    private final Set<Integer> rungs;

    public RungRow(int width, Set<Integer> rungs) {
        validateRange(width, rungs);
        RowRule.validateNoOverlap(width - 1, rungs::contains);
        this.width = width;
        this.rungs = Set.copyOf(rungs);
    }

    private static void validateRange(int width, Set<Integer> rungs) {
        boolean outOfRange = rungs.stream()
                .anyMatch(rung -> rung < 0 || rung >= width - 1);
        if (outOfRange) {
            throw new IllegalArgumentException("가로대는 0 이상 너비-2 이하의 열에만 놓을 수 있습니다.");
        }
    }

    public Position move(Position position) {
        if (hasRungAt(position.value())) {
            return position.right();
        }
        if (hasRungAt(position.value() - 1)) {
            return position.left();
        }
        return position;
    }

    private boolean hasRungAt(int column) {
        return rungs.contains(column);
    }

    public RowShape render() {
        return new RowShape(IntStream.range(0, width - 1)
                .mapToObj(rungs::contains)
                .toList());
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
        return width == rungRow.width && rungs.equals(rungRow.rungs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, rungs);
    }
}