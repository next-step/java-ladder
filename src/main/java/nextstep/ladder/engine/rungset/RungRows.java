package nextstep.ladder.engine.rungset;

import nextstep.ladder.domain.Height;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.stream.IntStream;

public class RungRows {

    private final List<RungRow> rows;

    public RungRows(int countOfPlayers, Height height, BooleanSupplier generator) {
        this.rows = IntStream.range(0, height.value())
                .mapToObj(ignored -> new RungRow(countOfPlayers, generator))
                .toList();
    }

    public List<RungRow> values() {
        return rows;
    }

    public int ride(int start) {
        int position = start;
        for (RungRow row : rows) {
            position = row.move(position);
        }
        return position;
    }
}
