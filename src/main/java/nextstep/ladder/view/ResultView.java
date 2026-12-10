package nextstep.ladder.view;

import nextstep.ladder.dto.LadderShape;
import nextstep.ladder.dto.LineShape;
import nextstep.ladder.dto.ParticipantsShape;
import nextstep.ladder.dto.PlayerResult;

import java.util.List;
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

    public static void viewLadder(LadderShape ladderShape) {
        ParticipantsShape participants = ladderShape.participants();
        System.out.println();
        System.out.println("사다리 결과");
        System.out.println();
        System.out.println(toTextRow(participants.names()));
        for (LineShape line : ladderShape.lines()) {
            System.out.println(toLineRow(line));
        }
        System.out.println(toTextRow(participants.prizes()));
    }

    public static void viewResult(PlayerResult playerResult) {
        viewResultTitle();
        System.out.println(playerResult.prize());
    }

    public static void viewResults(List<PlayerResult> playerResults) {
        viewResultTitle();
        for (PlayerResult playerResult : playerResults) {
            System.out.println(playerResult.name() + RESULT_DELIMITER + playerResult.prize());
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
