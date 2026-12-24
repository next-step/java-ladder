package nextstep.ladder.view;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LineView {

    private static final String LEG = "|";
    private static final String RUNG = "-----";
    private static final String BLANK = "     ";

    private LineView() {
    }

    static String toLine(boolean[] rungs) {
        return IntStream.range(0, rungs.length)
                .mapToObj(column -> toCell(rungs[column]))
                .collect(Collectors.joining(LEG, LEG, LEG));
    }

    private static String toCell(boolean hasRung) {
        if (hasRung) {
            return RUNG;
        }
        return BLANK;
    }
}
