package nextstep.ladder.view;

import nextstep.ladder.domain.LadderCanvas;

public class OutputView implements LadderCanvas {

    private static final String NAME_FORMAT = "%5s ";
    private static final String LINE_START = "    |";
    private static final String CONNECTED = "-----|";
    private static final String DISCONNECTED = "     |";

    public void printResultHeader() {
        System.out.println();
        System.out.println("실행결과");
        System.out.println();
    }

    @Override
    public void drawName(String name) {
        System.out.printf(NAME_FORMAT, name);
    }

    @Override
    public void startLine() {
        System.out.print(LINE_START);
    }

    @Override
    public void drawConnected() {
        System.out.print(CONNECTED);
    }

    @Override
    public void drawDisconnected() {
        System.out.print(DISCONNECTED);
    }

    @Override
    public void endLine() {
        System.out.println();
    }
}
