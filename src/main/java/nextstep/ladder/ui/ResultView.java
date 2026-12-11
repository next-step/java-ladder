package nextstep.ladder.ui;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import nextstep.ladder.engine.LadderResult;

public class ResultView {

    private static final String COLUMN_FORMAT = "%-6s";
    private static final String CONNECTED_POINT = "-----";
    private static final String DISCONNECTED_POINT = "     ";
    private static final String RAIL = "|";

    private ResultView() {
    }

    public static void printLadder(LadderResult ladderResult) {
        System.out.println();
        System.out.println("사다리 결과");
        System.out.println();
        printColumns(ladderResult.participantNames());
        ladderResult.lines().forEach(ResultView::printLine);
        printColumns(ladderResult.prizeNames());
    }

    public static void printPrize(String prize) {
        System.out.println();
        System.out.println("실행 결과");
        System.out.println(prize);
    }

    public static void printAllResults(Map<String, String> results) {
        System.out.println();
        System.out.println("실행 결과");
        results.forEach((name, prize) -> System.out.println(name + " : " + prize));
    }

    public static void printError(String message) {
        System.out.println(message);
    }

    private static void printColumns(List<String> values) {
        String formatted = values.stream()
                .map(value -> String.format(COLUMN_FORMAT, value))
                .collect(Collectors.joining());
        System.out.println(formatted);
    }

    private static void printLine(List<Boolean> points) {
        String formatted = points.stream()
                .map(ResultView::formatPoint)
                .collect(Collectors.joining(RAIL, RAIL, RAIL));
        System.out.println(formatted);
    }

    private static String formatPoint(boolean connected) {
        if (connected) {
            return CONNECTED_POINT;
        }
        return DISCONNECTED_POINT;
    }
}