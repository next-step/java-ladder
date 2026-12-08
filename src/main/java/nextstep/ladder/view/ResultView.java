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

    public void printLadder(Participants participants, Ladder ladder) {
        System.out.println();
        System.out.println("실행결과");
        System.out.println();
        printNames(participants);
        ladder.lines().forEach(this::printLine);
    }

    private void printNames(Participants participants) {
        String names = participants.names().stream()
                .map(this::formatName)
                .collect(Collectors.joining());
        System.out.println(names);
    }

    private String formatName(Name name) {
        return String.format(NAME_FORMAT, name.value());
    }

    private void printLine(Line line) {
        String points = line.points().stream()
                .map(this::formatPoint)
                .collect(Collectors.joining(RAIL, RAIL, RAIL));
        System.out.println(points);
    }

    private String formatPoint(boolean connected) {
        if (connected) {
            return CONNECTED_POINT;
        }
        return DISCONNECTED_POINT;
    }
}