package nextstep.ladder.domain;

public interface LadderCanvas {

    void drawName(String name);

    void startLine();

    void drawConnected();

    void drawDisconnected();

    void endLine();
}
