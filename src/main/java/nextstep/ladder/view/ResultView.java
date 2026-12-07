package nextstep.ladder.view;

import nextstep.ladder.dto.LadderShape;
import nextstep.ladder.dto.LineShape;

import java.util.List;
import java.util.stream.Collectors;

public class ResultView {

    private static final String LINE_INDENT = "    ";
    private static final String FIRST_NAME_FORMAT = "%" + (LINE_INDENT.length() + 1) + "s";
    private static final String NAME_FORMAT = "%6s";
    private static final String BRIDGE = "|-----";
    private static final String EMPTY = "|     ";
    private static final String PILLAR = "|";
    private static final int FIRST_NAME = 1;

    public static void viewLadder(LadderShape ladderShape) {
        System.out.println();
        System.out.println("실행결과");
        System.out.println();
        System.out.println(toNameRow(ladderShape.names()));
        for (LineShape line : ladderShape.lines()) {
            System.out.println(toLineRow(line));
        }
    }

    public static void viewError(String message) {
        System.out.println("[ERROR] " + message);
    }

    private static String toNameRow(List<String> names) {
        String firstName = String.format(FIRST_NAME_FORMAT, names.getFirst());
        String otherNames = names.stream()
                .skip(FIRST_NAME)
                .map(name -> String.format(NAME_FORMAT, name))
                .collect(Collectors.joining());
        return firstName + otherNames;
    }

    private static String toLineRow(LineShape line) {
        String bridges = line.bridges()
                .stream()
                .map(ResultView::toBridge)
                .collect(Collectors.joining());
        return LINE_INDENT + bridges + PILLAR;
    }

    private static String toBridge(boolean hasBridge) {
        if (hasBridge) {
            return BRIDGE;
        }
        return EMPTY;
    }
}
