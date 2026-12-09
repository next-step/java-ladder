package nextstep.ladder.domain;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class Ladder {

    private final List<Line> lines;

    public Ladder(Height height, Participants participants, LineGenerator lineGenerator) {
        this(height.generateLines(() -> new Line(participants, lineGenerator)));
    }

    public Ladder(Line... lines) {
        this(List.of(lines));
    }

    public Ladder(List<Line> lines) {
        this.lines = List.copyOf(lines);
    }

    public int climb(int startPosition) {
        int position = startPosition;
        for (Line line : lines) {
            position = line.move(position);
        }
        return position;
    }

    public EndPositions endPositions(int participantCount) {
        return new EndPositions(IntStream.range(0, participantCount)
                .map(this::climb)
                .boxed()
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