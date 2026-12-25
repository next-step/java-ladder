package nextstep.ladder.engine.chain;

import nextstep.ladder.domain.Height;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.stream.IntStream;

public class Lines {

    private final List<Line> lines;

    public Lines(int countOfPlayers, Height height, BooleanSupplier generator) {
        this.lines = IntStream.range(0, height.value())
                .mapToObj(ignored -> new Line(countOfPlayers, generator))
                .toList();
    }

    public List<Line> values() {
        return lines;
    }

    public int ride(int start) {
        int position = start;
        for (Line line : lines) {
            position = line.move(position);
        }
        return position;
    }
}
