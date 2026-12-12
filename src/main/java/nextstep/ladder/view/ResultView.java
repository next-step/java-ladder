package nextstep.ladder.view;

import nextstep.ladder.domain.Direction;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Line;
import nextstep.ladder.domain.Players;

import java.util.List;
import java.util.stream.Collectors;

public class ResultView {

    private static final int NAME_WIDTH = 5;
    private static final String NAME_DELIMITER = " ";
    private static final String LEG = "|";
    private static final String RUNG = "-----";
    private static final String BLANK = "     ";
    private static final String INDENT = "    ";

    private ResultView() {
    }

    public static void printResult(Players players, Ladder ladder) {
        System.out.println();
        System.out.println("실행결과");
        System.out.println();
        System.out.println(toNameLine(players));
        ladder.lines().forEach(line -> System.out.println(INDENT + toLine(line)));
    }

    static String toNameLine(Players players) {
        return players.names().stream()
                .map(ResultView::pad)
                .collect(Collectors.joining(NAME_DELIMITER));
    }

    private static String pad(String name) {
        return String.format("%" + NAME_WIDTH + "s", name);
    }

    static String toLine(Line line) {
        List<Direction> directions = line.directions();
        return directions.stream()
                .limit(directions.size() - 1L)
                .map(ResultView::toCell)
                .collect(Collectors.joining(LEG, LEG, LEG));
    }

    private static String toCell(Direction direction) {
        if (direction.right()) {
            return RUNG;
        }
        return BLANK;
    }
}
