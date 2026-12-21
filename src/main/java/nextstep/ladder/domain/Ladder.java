package nextstep.ladder.domain;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.stream.IntStream;

public class Ladder {

    private final List<Line> lines;

    public Ladder(Players players, Height height, BooleanSupplier generator) {
        this.lines = toLines(players, height, generator);
    }

    public List<Line> lines() {
        return lines;
    }

    public int ride(int start) {
        int position = start;
        for (Line line : lines) {
            position = line.move(position);
        }
        return position;
    }

    private static List<Line> toLines(Players players, Height height, BooleanSupplier generator) {
        return IntStream.range(0, height.value())
                .mapToObj(ignored -> new Line(players.count(), generator))
                .toList();
    }
}
