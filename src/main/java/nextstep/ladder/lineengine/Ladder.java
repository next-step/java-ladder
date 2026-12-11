package nextstep.ladder.lineengine;

import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.LineGenerator;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Position;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class Ladder {

    private final List<Line> lines;

    public Ladder(Height height, Participants participants, LineGenerator lineGenerator) {
        this(IntStream.range(0, height.value())
                .mapToObj(row -> new Line(participants, lineGenerator))
                .toList());
    }

    public Ladder(Line... lines) {
        this(List.of(lines));
    }

    public Ladder(List<Line> lines) {
        this.lines = List.copyOf(lines);
    }

    public Position climb(Position startPosition) {
        Position position = startPosition;
        for (Line line : lines) {
            position = line.move(position);
        }
        return position;
    }

    public EndPositions endPositions(int participantCount) {
        return new EndPositions(IntStream.range(0, participantCount)
                .mapToObj(Position::new)
                .map(this::climb)
                .toList());
    }

    public List<Line> lines() {
        return lines;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Ladder ladder = (Ladder) other;
        return lines.equals(ladder.lines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lines);
    }
}