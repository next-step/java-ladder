package nextstep.ladder.domain;

import java.util.List;
import java.util.Objects;

public class Ladder {

    private final List<Line> lines;

    public Ladder(List<Line> lines) {
        this.lines = List.copyOf(lines);
    }

    public Ladder(Line... lines) {
        this(List.of(lines));
    }

    public static Ladder of(Height height, Participants participants, LineGenerator lineGenerator) {
        return new Ladder(height.generateLines(() -> Line.of(participants, lineGenerator)));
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