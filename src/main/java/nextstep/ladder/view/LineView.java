package nextstep.ladder.view;

import nextstep.ladder.domain.Direction;
import nextstep.ladder.domain.Line;

import java.util.stream.Collectors;

public class LineView {

    private static final String LEG = "|";
    private static final String RUNG = "-----";
    private static final String BLANK = "     ";

    private LineView() {
    }

    static String toLine(Line line) {
        return line.directions().stream()
                .limit(line.size() - 1L)
                .map(LineView::toCell)
                .collect(Collectors.joining(LEG, LEG, LEG));
    }

    private static String toCell(Direction direction) {
        if (direction == Direction.RIGHT) {
            return RUNG;
        }
        return BLANK;
    }
}
