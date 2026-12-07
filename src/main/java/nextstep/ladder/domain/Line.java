package nextstep.ladder.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Line {

    private static final int LAST_PILLAR = 1;

    private final List<Boolean> points;

    public Line(int width, LineStrategy lineStrategy) {
        this(createPoints(width, lineStrategy));
    }

    public Line(List<Boolean> points) {
        validateNotEmpty(points);
        validateOverlap(points);
        this.points = List.copyOf(points);
    }

    private void validateNotEmpty(List<Boolean> points) {
        if (points.isEmpty()) {
            throw new RuntimeException("한 줄에는 가로 칸이 하나 이상 있어야 합니다.");
        }
    }

    private void validateOverlap(List<Boolean> points) {
        for (int index = 1; index < points.size(); index++) {
            validateNotOverlapped(points, index);
        }
    }

    private void validateNotOverlapped(List<Boolean> points, int index) {
        if (points.get(index - 1) && points.get(index)) {
            throw new RuntimeException("가로 라인은 이웃한 칸끼리 겹칠 수 없습니다.");
        }
    }

    private static List<Boolean> createPoints(int width, LineStrategy lineStrategy) {
        List<Boolean> points = new ArrayList<>();
        for (int index = 0; index < width - LAST_PILLAR; index++) {
            points.add(nextPoint(points, lineStrategy));
        }
        return points;
    }

    private static boolean nextPoint(List<Boolean> points, LineStrategy lineStrategy) {
        if (hasLeftPoint(points)) {
            return false;
        }
        return lineStrategy.canDraw();
    }

    private static boolean hasLeftPoint(List<Boolean> points) {
        return !points.isEmpty() && points.getLast();
    }

    public int width() {
        return points.size() + LAST_PILLAR;
    }

    public List<Boolean> toPoints() {
        return points;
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
