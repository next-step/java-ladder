package nextstep.ladder.domain;

import java.util.ArrayList;
import java.util.List;

class RecordingCanvas implements LadderCanvas {

    private final List<String> drawn = new ArrayList<>();

    @Override
    public void drawName(String name) {
        drawn.add(name);
    }

    @Override
    public void startLine() {
        drawn.add("startLine");
    }

    @Override
    public void drawConnected() {
        drawn.add("connected");
    }

    @Override
    public void drawDisconnected() {
        drawn.add("disconnected");
    }

    @Override
    public void endLine() {
        drawn.add("endLine");
    }

    String result() {
        return String.join(",", drawn);
    }
}
