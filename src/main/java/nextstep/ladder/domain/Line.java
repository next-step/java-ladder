package nextstep.ladder.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Line {

    private static final int MIN_WIDTH = 2;
    private static final int LAST_PILLAR = 1;

    private final List<Point> points;

    public Line(int width, LineStrategy lineStrategy) {
        this(createPoints(width, lineStrategy));
    }

    public Line(Boolean... bridges) {
        this(createPoints(bridges));
    }

    public Line(List<Point> points) {
        validateWidth(points);
        validateEdges(points);
        validateMatched(points);
        this.points = List.copyOf(points);
    }

    private void validateWidth(List<Point> points) {
        if (points.size() < MIN_WIDTH) {
            throw new RuntimeException("한 줄에는 기둥이 " + MIN_WIDTH + "개 이상 있어야 합니다.");
        }
    }

    private void validateEdges(List<Point> points) {
        Point first = points.getFirst();
        Point last = points.getLast();
        if (first.hasLeft() || last.hasRight()) {
            throw new RuntimeException("양 끝 기둥은 바깥쪽으로 가로 라인을 놓을 수 없습니다.");
        }
    }

    private void validateMatched(List<Point> points) {
        for (int index = 1; index < points.size(); index++) {
            validateMatchedWithPrevious(points, index);
        }
    }

    private void validateMatchedWithPrevious(List<Point> points, int index) {
        Point previous = points.get(index - 1);
        Point current = points.get(index);
        if (!previous.matchesNext(current)) {
            throw new RuntimeException("이웃한 기둥끼리 가로 라인이 맞물려야 합니다.");
        }
    }

    private static List<Point> createPoints(int width, LineStrategy lineStrategy) {
        List<Point> points = new ArrayList<>();
        for (int index = 0; index < width - LAST_PILLAR; index++) {
            points.add(nextPoint(points, lineStrategy));
        }
        points.add(new Point(hasLeft(points), false));
        return points;
    }

    private static Point nextPoint(List<Point> points, LineStrategy lineStrategy) {
        boolean left = hasLeft(points);
        return new Point(left, canDrawRight(left, lineStrategy));
    }

    private static boolean canDrawRight(boolean left, LineStrategy lineStrategy) {
        if (left) {
            return false;
        }
        return lineStrategy.canDraw();
    }

    private static boolean hasLeft(List<Point> points) {
        if (points.isEmpty()) {
            return false;
        }
        Point previous = points.getLast();
        return previous.hasRight();
    }

    private static List<Point> createPoints(Boolean[] bridges) {
        List<Point> points = new ArrayList<>();
        for (int index = 0; index <= bridges.length; index++) {
            points.add(new Point(hasBridge(bridges, index - 1), hasBridge(bridges, index)));
        }
        return points;
    }

    private static boolean hasBridge(Boolean[] bridges, int index) {
        return 0 <= index && index < bridges.length && bridges[index];
    }

    public int width() {
        return points.size();
    }

    public List<Boolean> toBridges() {
        return points.subList(0, width() - LAST_PILLAR)
                .stream()
                .map(Point::hasRight)
                .toList();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Line otherLine)) {
            return false;
        }
        return points.equals(otherLine.points);
    }

    @Override
    public int hashCode() {
        return Objects.hash(points);
    }
}
