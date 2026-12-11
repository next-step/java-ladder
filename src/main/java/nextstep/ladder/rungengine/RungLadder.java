package nextstep.ladder.rungengine;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.IntStream;
import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.LineGenerator;
import nextstep.ladder.enginecore.Position;

public class RungLadder {

    private final int width;
    private final List<Set<Integer>> rungRows;

    public RungLadder(Height height, int width, LineGenerator lineGenerator) {
        this(width, IntStream.range(0, height.value())
                .mapToObj(row -> generateRungRow(width, lineGenerator))
                .toList());
    }

    public RungLadder(int width, List<Set<Integer>> rungRows) {
        this.width = width;
        this.rungRows = rungRows.stream()
                .map(RungLadder::validateRungRow)
                .map(Set::copyOf)
                .toList();
    }

    private static Set<Integer> validateRungRow(Set<Integer> rungRow) {
        boolean overlapped = rungRow.stream().anyMatch(rung -> rungRow.contains(rung - 1));
        if (overlapped) {
            throw new IllegalArgumentException("가로 라인은 연속으로 겹칠 수 없습니다.");
        }
        return rungRow;
    }

    private static Set<Integer> generateRungRow(int width, LineGenerator lineGenerator) {
        Set<Integer> rungRow = new LinkedHashSet<>();
        for (int rung = 0; rung < width - 1; rung++) {
            addRungIfPossible(rungRow, rung, lineGenerator);
        }
        return rungRow;
    }

    private static void addRungIfPossible(Set<Integer> rungRow, int rung, LineGenerator lineGenerator) {
        if (rungRow.contains(rung - 1)) {
            return;
        }
        if (lineGenerator.generate()) {
            rungRow.add(rung);
        }
    }

    public Position climb(Position startPosition) {
        int column = startPosition.value();
        for (Set<Integer> rungRow : rungRows) {
            column = moveColumn(rungRow, column);
        }
        return new Position(column);
    }

    private int moveColumn(Set<Integer> rungRow, int column) {
        if (rungRow.contains(column)) {
            return column + 1;
        }
        if (rungRow.contains(column - 1)) {
            return column - 1;
        }
        return column;
    }

    public EndPositions endPositions() {
        return new EndPositions(IntStream.range(0, width)
                .mapToObj(Position::new)
                .map(this::climb)
                .toList());
    }

    public List<List<Boolean>> renderRows() {
        return rungRows.stream()
                .map(this::renderRow)
                .toList();
    }

    private List<Boolean> renderRow(Set<Integer> rungRow) {
        return IntStream.range(0, width - 1)
                .mapToObj(rungRow::contains)
                .toList();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        RungLadder rungLadder = (RungLadder) other;
        return width == rungLadder.width && rungRows.equals(rungLadder.rungRows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, rungRows);
    }
}
