package nextstep.ladder.view;

import nextstep.ladder.engine.LadderGame;

import java.util.List;
import java.util.stream.Collectors;

public class LadderView {

    private static final String COLUMN_FORMAT = "%5s";
    private static final String INDENT = "    ";

    private LadderView() {
    }

    public static void printLadder(LadderGame game) {
        System.out.println();
        System.out.println("사다리 결과");
        System.out.println();
        System.out.println(toColumnLine(game.names()));
        for (boolean[] rungs : game.rungs()) {
            System.out.println(INDENT + LineView.toLine(rungs));
        }
        System.out.println(toColumnLine(game.prizes()));
    }

    static String toColumnLine(List<String> values) {
        return values.stream()
                .map(value -> String.format(COLUMN_FORMAT, value))
                .collect(Collectors.joining(" "));
    }
}
