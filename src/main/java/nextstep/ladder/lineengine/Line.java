package nextstep.ladder.lineengine;

import nextstep.ladder.enginecore.LineGenerator;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Position;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class Line {

    private final List<Boolean> points;

    public Line(Participants participants, LineGenerator lineGenerator) {
        this(participants.count(), lineGenerator);
    }

    public Line(int participantCount, LineGenerator lineGenerator) {
        this(generatePoints(participantCount, lineGenerator));
    }

    public Line(Boolean... points) {
        this(List.of(points));
    }

    public Line(List<Boolean> points) {
        validateNoOverlap(points);
        this.points = List.copyOf(points);
    }

    private void validateNoOverlap(List<Boolean> points) {
        boolean overlapped = IntStream.range(1, points.size())
                .anyMatch(point -> points.get(point - 1) && points.get(point));
        if (overlapped) {
            throw new IllegalArgumentException("가로 라인은 연속으로 겹칠 수 없습니다.");
        }
    }

    private static List<Boolean> generatePoints(int participantCount, LineGenerator lineGenerator) {
        List<Boolean> points = new ArrayList<>();
        for (int point = 0; point < participantCount - 1; point++) {
            points.add(nextPoint(points, lineGenerator));
        }
        return points;
    }

    private static boolean nextPoint(List<Boolean> points, LineGenerator lineGenerator) {
        if (lastPointConnected(points)) {
            return false;
        }
        return lineGenerator.generate();
    }

    private static boolean lastPointConnected(List<Boolean> points) {
        if (points.isEmpty()) {
            return false;
        }
        return points.get(points.size() - 1);
    }

    public Position move(Position position) {
        if (hasLeftLine(position)) {
            return position.left();
        }
        if (hasRightLine(position)) {
            return position.right();
        }
        return position;
    }

    private boolean hasLeftLine(Position position) {
        return hasLineAt(position.value() - 1);
    }

    private boolean hasRightLine(Position position) {
        return hasLineAt(position.value());
    }

    private boolean hasLineAt(int point) {
        if (point < 0 || point >= points.size()) {
            return false;
        }
        return points.get(point);
    }

    public List<Boolean> points() {
        return points;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Line line = (Line) other;
        return points.equals(line.points);
    }

    @Override
    public int hashCode() {
        return Objects.hash(points);
    }
}