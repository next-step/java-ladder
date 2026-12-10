package nextstep.ladder.domain;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Line {

    private final List<Rung> values;

    public Line(int width, RungStrategy strategy) {
        this(rungs(width, strategy));
    }

    public Line(List<Rung> values) {
        validate(values);
        this.values = List.copyOf(values);
    }

    public void draw(LadderCanvas canvas) {
        canvas.startLine();
        values.forEach(value -> value.draw(canvas));
        canvas.endLine();
    }

    private static List<Rung> rungs(int width, RungStrategy strategy) {
        return Stream.iterate(strategy.rung(), rung -> rung.next(strategy))
                .limit(width)
                .toList();
    }

    private static void validate(List<Rung> values) {
        if (hasConsecutiveConnected(values)) {
            throw new IllegalArgumentException("연결된 가로 라인이 연속될 수 없습니다.");
        }
    }

    private static boolean hasConsecutiveConnected(List<Rung> values) {
        return IntStream.range(1, values.size())
                .anyMatch(index -> values.get(index - 1) == Rung.CONNECTED
                        && values.get(index) == Rung.CONNECTED);
    }
}
