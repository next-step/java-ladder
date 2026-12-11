package nextstep.ladder.view;

import java.util.stream.Collectors;
import java.util.stream.IntStream;
import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Line;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Participants;
import nextstep.ladder.domain.Position;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;

public class ResultView {

    private static final String COLUMN_FORMAT = "%-6s";
    private static final String CONNECTED_POINT = "-----";
    private static final String DISCONNECTED_POINT = "     ";
    private static final String RAIL = "|";

    private ResultView() {
    }

    public static void printLadder(Participants participants, Ladder ladder, Prizes prizes) {
        System.out.println();
        System.out.println("사다리 결과");
        System.out.println();
        printNames(participants);
        ladder.lines().forEach(ResultView::printLine);
        printPrizes(prizes);
    }

    public static void printPrize(Prize prize) {
        System.out.println();
        System.out.println("실행 결과");
        System.out.println(prize.value());
    }

    public static void printAllResults(GameResult gameResult) {
        System.out.println();
        System.out.println("실행 결과");
        gameResult.all().forEach((name, prize) ->
                System.out.println(name.value() + " : " + prize.value()));
    }

    public static void printError(String message) {
        System.out.println(message);
    }

    private static void printPrizes(Prizes prizes) {
        String formattedPrizes = IntStream.range(0, prizes.count())
                .mapToObj(Position::new)
                .map(prizes::prizeAt)
                .map(ResultView::formatPrize)
                .collect(Collectors.joining());
        System.out.println(formattedPrizes);
    }

    private static String formatPrize(Prize prize) {
        return String.format(COLUMN_FORMAT, prize.value());
    }

    private static void printNames(Participants participants) {
        String names = participants.names().stream()
                .map(ResultView::formatName)
                .collect(Collectors.joining());
        System.out.println(names);
    }

    private static String formatName(Name name) {
        return String.format(COLUMN_FORMAT, name.value());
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