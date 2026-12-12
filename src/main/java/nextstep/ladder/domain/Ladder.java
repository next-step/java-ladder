package nextstep.ladder.domain;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.stream.IntStream;

public class Ladder {

    private static final int MIN_HEIGHT = 1;

    private final List<Line> lines;

    public Ladder(Players players, int height, BooleanSupplier generator) {
        if (height < MIN_HEIGHT) {
            throw new IllegalArgumentException("사다리 높이는 " + MIN_HEIGHT + " 이상이어야 한다: " + height);
        }
        this.lines = toLines(players, height, generator);
    }

    public List<Line> lines() {
        return lines;
    }

    private static List<Line> toLines(Players players, int height, BooleanSupplier generator) {
        return IntStream.range(0, height)
                .mapToObj(ignored -> new Line(players.count(), generator))
                .toList();
    }
}
