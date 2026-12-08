package nextstep.ladder.view;

import java.util.stream.Collectors;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Line;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Participants;

public class ResultView {

    private static final String NAME_FORMAT = "%-6s";
    private static final String CONNECTED_POINT = "-----";
    private static final String DISCONNECTED_POINT = "     ";
    private static final String RAIL = "|";

    private ResultView() {
    }

    public static void printLadder(Participants participants, Ladder ladder) {
        System.out.println();
        System.out.println("실행결과");
        System.out.println();
        printNames(participants);
        ladder.lines().forEach(ResultView::printLine);
    }

    private static void printNames(Participants participants) {
        String names = participants.names().stream()
                .map(ResultView::formatName)
                .collect(Collectors.joining());
        System.out.println(names);
    }

    private static String formatName(Name name) {
        return String.format(NAME_FORMAT, name.value());
    }

    private static void printLine(Line line) {
        String points = line.points().stream()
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