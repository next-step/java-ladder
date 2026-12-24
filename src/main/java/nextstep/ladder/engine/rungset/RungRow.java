package nextstep.ladder.engine.rungset;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BooleanSupplier;

/** 사다리 한 줄. 발판이 걸린 칸 번호만 들고 있다. */
public class RungRow {

    private static final int MIN_PLAYERS = 2;

    private final Set<Integer> columns;
    private final int width;

    public RungRow(int countOfPlayers, BooleanSupplier generator) {
        if (countOfPlayers < MIN_PLAYERS) {
            throw new IllegalArgumentException("사다리 한 줄은 " + MIN_PLAYERS + "명 이상이어야 한다: " + countOfPlayers);
        }
        this.width = countOfPlayers;
        this.columns = toColumns(countOfPlayers, generator);
    }

    public boolean hasRung(int column) {
        return columns.contains(column);
    }

    public int size() {
        return width;
    }

    public int move(int position) {
        if (columns.contains(position)) {
            return position + 1;
        }
        if (columns.contains(position - 1)) {
            return position - 1;
        }
        return position;
    }

    private static Set<Integer> toColumns(int countOfPlayers, BooleanSupplier generator) {
        Set<Integer> columns = new HashSet<>();
        for (int column = 0; column < countOfPlayers - 1; column++) {
            addIfFree(columns, column, generator);
        }
        return Set.copyOf(columns);
    }

    private static void addIfFree(Set<Integer> columns, int column, BooleanSupplier generator) {
        if (columns.contains(column - 1)) {
            return;
        }
        if (generator.getAsBoolean()) {
            columns.add(column);
        }
    }
}
