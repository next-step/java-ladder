package nextstep.ladder.domain;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Ladder {

    private final List<Line> lines;

    public Ladder(Height height, int width, LineGenerator lineGenerator) {
        this(height.generateLines(() -> new Line(width, lineGenerator)));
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

    public MatchingResult play() {
        Map<Position, Position> result = new LinkedHashMap<>();
        for (int start = 0; start < width(); start++) {
            Position startPosition = new Position(start);
            result.put(startPosition, climb(startPosition));
        }
        return new MatchingResult(result);
    }

    private int width() {
        return lines.get(0).width();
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