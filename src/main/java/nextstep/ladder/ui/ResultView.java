package nextstep.ladder.ui;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import nextstep.ladder.engine.LadderGame;

public class ResultView {

    private static final String COLUMN_FORMAT = "%-6s";
    private static final String CONNECTED_POINT = "-----";
    private static final String DISCONNECTED_POINT = "     ";
    private static final String RAIL = "|";

    private ResultView() {
    }

    public static void printLadder(LadderGame ladderGame) {
        System.out.println();
        System.out.println("사다리 결과");
        System.out.println();
        printColumns(ladderGame.names());
        ladderGame.rows().forEach(ResultView::printRow);
        printColumns(ladderGame.prizes());
    }

    public static void printPrize(String prize) {
        System.out.println();
        System.out.println("실행 결과");
        System.out.println(prize);
    }

    public static void printAllResults(Map<String, String> results) {
        System.out.println();
        System.out.println("실행 결과");
        results.forEach((name, prize) ->
                System.out.println(name + " : " + prize));
    }

    public static void printError(String message) {
        System.out.println(message);
    }

    private static void printColumns(List<String> values) {
        String columns = values.stream()
                .map(value -> String.format(COLUMN_FORMAT, value))
                .collect(Collectors.joining());
        System.out.println(columns);
    }

    private static void printRow(List<Boolean> row) {
        String points = row.stream()
                .map(ResultView::formatPoint)
                .collect(Collectors.joining(RAIL, RAIL, RAIL));
        System.out.println(points);
    }

    private static String formatPoint(boolean connected) {
        if (connected) {
            return CONNECTED_POINT;
        }
        return DISCONNECTED_POINT;
    }
}