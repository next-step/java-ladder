package nextstep.ladder.view;

import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Players;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;

import java.util.List;
import java.util.stream.Collectors;

public class LadderView {

    private static final String COLUMN_FORMAT = "%5s";
    private static final String INDENT = "    ";

    private LadderView() {
    }

    public static void printLadder(Players players, Ladder ladder, Prizes prizes) {
        System.out.println();
        System.out.println("사다리 결과");
        System.out.println();
        System.out.println(toNameLine(players));
        ladder.lines().forEach(line -> System.out.println(INDENT + LineView.toLine(line)));
        System.out.println(toPrizeLine(prizes));
    }

    static String toNameLine(Players players) {
        return toColumnLine(players.names().stream().map(Name::value).toList());
    }

    static String toPrizeLine(Prizes prizes) {
        return toColumnLine(prizes.values().stream().map(Prize::value).toList());
    }

    private static String toColumnLine(List<String> values) {
        return values.stream()
                .map(value -> String.format(COLUMN_FORMAT, value))
                .collect(Collectors.joining(" "));
    }


}
