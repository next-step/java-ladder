package nextstep.ladder.domain;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class Ladder {

    private final List<Line> lines;

    public Ladder(List<Line> lines) {
        this.lines = List.copyOf(lines);
    }

    public static Ladder of(Height height, int participantCount, LineGenerator lineGenerator) {
        List<Line> lines = Stream.generate(() -> Line.of(participantCount, lineGenerator))
                .limit(height.value())
                .toList();
        return new Ladder(lines);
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