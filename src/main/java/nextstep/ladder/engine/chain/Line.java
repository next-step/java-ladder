package nextstep.ladder.engine.chain;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class Line {

    private static final int MIN_PLAYERS = 2;

    private final List<Direction> directions;

    public Line(int countOfPlayers, BooleanSupplier generator) {
        if (countOfPlayers < MIN_PLAYERS) {
            throw new IllegalArgumentException("사다리 한 줄은 " + MIN_PLAYERS + "명 이상이어야 한다: " + countOfPlayers);
        }
        this.directions = toDirections(countOfPlayers, generator);
    }


    public boolean hasRung(int column) {
        return directions.get(column) == Direction.RIGHT;
    }

    public int size() {
        return directions.size();
    }

    public int move(int position) {
        return directions.get(position).move(position);
    }

    private static List<Direction> toDirections(int countOfPlayers, BooleanSupplier generator) {
        List<Direction> directions = new ArrayList<>();
        Direction current = Direction.first(generator);
        directions.add(current);
        for (int position = 1; position < countOfPlayers - 1; position++) {
            current = current.next(generator);
            directions.add(current);
        }
        directions.add(current.last());
        return List.copyOf(directions);
    }
}
