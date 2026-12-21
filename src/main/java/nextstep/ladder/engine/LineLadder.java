package nextstep.ladder.engine;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class LineLadder implements Ladder {

    private static final int SAME_WIDTH = 1;

    private final List<Line> lines;

    public LineLadder(int width, Height height, BridgeStrategy bridgeStrategy) {
        this(createLines(width, height, bridgeStrategy));
    }

    public LineLadder(List<Line> lines) {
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

    private static List<Line> createLines(int width, Height height, BridgeStrategy bridgeStrategy) {
        return IntStream.range(0, height.count())
                .mapToObj(index -> new Line(width, bridgeStrategy))
                .toList();
    }

    @Override
    public int width() {
        Line firstLine = lines.getFirst();
        return firstLine.width();
    }

    @Override
    public int move(int start) {
        int position = start;
        for (Line line : lines) {
            position = line.move(position);
        }
        return position;
    }

    @Override
    public List<List<Boolean>> toBridges() {
        return lines.stream()
                .map(Line::toBridges)
                .toList();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LineLadder otherLadder)) {
            return false;
        }
        return lines.equals(otherLadder.lines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lines);
    }
}
