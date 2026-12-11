package nextstep.ladder.rungengine;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;
import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.Ladder;
import nextstep.ladder.enginecore.LadderShape;
import nextstep.ladder.enginecore.Position;

public class RungLadder implements Ladder {

    private final int width;
    private final List<RungRow> rungRows;

    public RungLadder(Height height, int width, RungRowGenerator rowGenerator) {
        this(width, IntStream.range(0, height.value())
                .mapToObj(row -> rowGenerator.generateRow(width))
                .toList());
    }

    public RungLadder(int width, List<RungRow> rungRows) {
        this.width = width;
        this.rungRows = List.copyOf(rungRows);
    }

    @Override
    public Position climb(Position startPosition) {
        Position position = startPosition;
        for (RungRow rungRow : rungRows) {
            position = rungRow.move(position);
        }
        return position;
    }

    @Override
    public EndPositions endPositions() {
        return new EndPositions(IntStream.range(0, width)
                .mapToObj(Position::new)
                .map(this::climb)
                .toList());
    }

    @Override
    public LadderShape render() {
        return new LadderShape(rungRows.stream()
                .map(RungRow::render)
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
        RungLadder rungLadder = (RungLadder) other;
        return width == rungLadder.width && rungRows.equals(rungLadder.rungRows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, rungRows);
    }
}