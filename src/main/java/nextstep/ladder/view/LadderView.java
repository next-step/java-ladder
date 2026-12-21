package nextstep.ladder.view;

import nextstep.ladder.domain.Direction;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Line;
import nextstep.ladder.domain.Players;

import java.util.stream.Collectors;

public class LadderView {

    private static final String NAME_FORMAT = "%5s";
    private static final String LEG = "|";
    private static final String RUNG = "-----";
    private static final String BLANK = "     ";
    private static final String INDENT = "    ";

    private LadderView() {
    }

    public static void printLadder(Players players, Ladder ladder) {
        System.out.println();
        System.out.println("실행결과");
        System.out.println();
        System.out.println(toNameLine(players));
        ladder.lines().forEach(line -> System.out.println(INDENT + toLine(line)));
    }

    static String toNameLine(Players players) {
        return players.names().stream()
                .map(name -> String.format(NAME_FORMAT, name.value()))
                .collect(Collectors.joining(" "));
    }

    static String toLine(Line line) {
        return line.directions().stream()
                .limit(line.directions().size() - 1L)
                .map(LadderView::toCell)
                .collect(Collectors.joining(LEG, LEG, LEG));
    }

    private static String toCell(Direction direction) {
        if (direction == Direction.RIGHT) {
            return RUNG;
        }
        return BLANK;
    }
}
