package nextstep.ladder.lineengine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Position;
import nextstep.ladder.enginecore.RowRule;
import nextstep.ladder.enginecore.RowShape;

public class Line {

    private final List<Point> points;

    public Line(Participants participants, LineGenerator lineGenerator) {
        this(participants.count(), lineGenerator);
    }

    public Line(int participantCount, LineGenerator lineGenerator) {
        this(generatePoints(participantCount, lineGenerator));
    }

    public Line(Point... points) {
        this(List.of(points));
    }

    public Line(List<Point> points) {
        validateNoOverlap(points);
        this.points = List.copyOf(points);
    }

    private void validateNoOverlap(List<Point> points) {
        RowRule.validateNoOverlap(points.size(), point -> points.get(point).isConnected());
    }

    private static List<Point> generatePoints(int participantCount, LineGenerator lineGenerator) {
        List<Point> points = new ArrayList<>();
        for (int point = 0; point < participantCount - 1; point++) {
            points.add(nextPoint(points, lineGenerator));
        }
        return points;
    }

    private static Point nextPoint(List<Point> points, LineGenerator lineGenerator) {
        if (lastPointConnected(points)) {
            return Point.DISCONNECTED;
        }
        return lineGenerator.generate();
    }

    private static boolean lastPointConnected(List<Point> points) {
        if (points.isEmpty()) {
            return false;
        }
        return points.get(points.size() - 1).isConnected();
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
        return points.get(point).isConnected();
    }

    public List<Point> points() {
        return points;
    }

    public RowShape render() {
        return new RowShape(points.stream()
                .map(Point::isConnected)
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
        Line line = (Line) other;
        return points.equals(line.points);
    }

    @Override
    public int hashCode() {
        return Objects.hash(points);
    }
}