package nextstep.ladder.view;

import nextstep.ladder.domain.Players;

import java.util.stream.Collectors;

public class ResultView {

    private static final int NAME_WIDTH = 5;
    private static final String NAME_DELIMITER = " ";

    private ResultView() {
    }

    static String toNameLine(Players players) {
        return players.names().stream()
                .map(ResultView::pad)
                .collect(Collectors.joining(NAME_DELIMITER));
    }

    private static String pad(String name) {
        return String.format("%" + NAME_WIDTH + "s", name);
    }
}
