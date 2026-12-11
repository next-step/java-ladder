package nextstep.ladder.lineengine;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;
import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.Ladder;
import nextstep.ladder.enginecore.LadderShape;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Position;

public class LineLadder implements Ladder {

    private final List<Line> lines;

    public LineLadder(Height height, Participants participants, LineGenerator lineGenerator) {
        this(IntStream.range(0, height.value())
                .mapToObj(row -> new Line(participants, lineGenerator))
                .toList());
    }

    public LineLadder(Line... lines) {
        this(List.of(lines));
    }

    public LineLadder(List<Line> lines) {
        this.lines = List.copyOf(lines);
    }

    @Override
    public Position climb(Position startPosition) {
        Position position = startPosition;
        for (Line line : lines) {
            position = line.move(position);
        }
        return position;
    }

    @Override
    public EndPositions endPositions() {
        return new EndPositions(IntStream.range(0, width())
                .mapToObj(Position::new)
                .map(this::climb)
                .toList());
    }

    private int width() {
        return lines.get(0).points().size() + 1;
    }

    @Override
    public LadderShape render() {
        return new LadderShape(lines.stream()
                .map(Line::render)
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
        LineLadder lineLadder = (LineLadder) other;
        return lines.equals(lineLadder.lines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lines);
    }
}
