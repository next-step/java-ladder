package nextstep.ladder.domain;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class Ladder {

    private final List<Line> lines;

    public Ladder(int countOfPerson, Height height, LineStrategy lineStrategy) {
        this(createLines(countOfPerson, height, lineStrategy));
    }

    public Ladder(List<Line> lines) {
        this.lines = List.copyOf(lines);
    }

    private static List<Line> createLines(int countOfPerson, Height height, LineStrategy lineStrategy) {
        return IntStream.range(0, height.count())
                .mapToObj(index -> new Line(countOfPerson, lineStrategy))
                .toList();
    }

    public List<List<Boolean>> toPoints() {
        return lines.stream()
                .map(Line::toPoints)
                .toList();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Ladder otherLadder)) {
            return false;
        }
        return lines.equals(otherLadder.lines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lines);
    }
}
