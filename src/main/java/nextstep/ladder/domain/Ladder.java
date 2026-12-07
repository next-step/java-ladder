package nextstep.ladder.domain;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class Ladder {

    private static final int SAME_WIDTH = 1;

    private final List<Line> lines;

    public Ladder(int countOfPerson, Height height, LineStrategy lineStrategy) {
        this(createLines(countOfPerson, height, lineStrategy));
    }

    public Ladder(List<Line> lines) {
        validateNotEmpty(lines);
        validateSameWidth(lines);
        this.lines = List.copyOf(lines);
    }

    private void validateNotEmpty(List<Line> lines) {
        if (lines.isEmpty()) {
            throw new RuntimeException("사다리에는 줄이 하나 이상 있어야 합니다.");
        }
    }

    private void validateSameWidth(List<Line> lines) {
        long widthKinds = lines.stream()
                .map(Line::width)
                .distinct()
                .count();
        if (widthKinds != SAME_WIDTH) {
            throw new RuntimeException("사다리의 모든 줄은 폭이 같아야 합니다.");
        }
    }

    private static List<Line> createLines(int countOfPerson, Height height, LineStrategy lineStrategy) {
        return IntStream.range(0, height.count())
                .mapToObj(index -> new Line(countOfPerson, lineStrategy))
                .toList();
    }

    public int width() {
        Line firstLine = lines.getFirst();
        return firstLine.width();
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
