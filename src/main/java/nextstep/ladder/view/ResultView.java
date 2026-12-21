package nextstep.ladder.view;

import nextstep.ladder.engine.LadderGame;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ResultView {

    private static final String LINE_INDENT = "    ";
    private static final String BRIDGE = "|-----";
    private static final String FIRST_TEXT_FORMAT = "%" + (LINE_INDENT.length() + 1) + "s";
    private static final String TEXT_FORMAT = "%" + BRIDGE.length() + "s";
    private static final String EMPTY = "|     ";
    private static final String PILLAR = "|";
    private static final int FIRST_TEXT = 1;
    private static final String RESULT_DELIMITER = " : ";

    public static void viewLadder(LadderGame ladderGame) {
        System.out.println();
        System.out.println("사다리 결과");
        System.out.println();
        System.out.println(toTextRow(ladderGame.toNames()));
        for (List<Boolean> bridges : ladderGame.toBridges()) {
            System.out.println(toLineRow(bridges));
        }
        System.out.println(toTextRow(ladderGame.toPrizes()));
    }

    public static void viewResult(String prize) {
        viewResultTitle();
        System.out.println(prize);
    }

    public static void viewResults(Map<String, String> results) {
        viewResultTitle();
        for (Map.Entry<String, String> result : results.entrySet()) {
            System.out.println(result.getKey() + RESULT_DELIMITER + result.getValue());
        }
    }

    private static void viewResultTitle() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void viewError(String message) {
        System.out.println("[ERROR] " + message);
    }

    private static String toTextRow(List<String> texts) {
        String firstText = String.format(FIRST_TEXT_FORMAT, texts.getFirst());
        String otherTexts = texts.stream()
                .skip(FIRST_TEXT)
                .map(text -> String.format(TEXT_FORMAT, text))
                .collect(Collectors.joining());
        return firstText + otherTexts;
    }

    private static String toLineRow(List<Boolean> line) {
        String bridges = line.stream()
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
