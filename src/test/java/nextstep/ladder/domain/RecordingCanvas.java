package nextstep.ladder.domain;

class RecordingCanvas implements LadderCanvas {

    private final StringBuilder drawn = new StringBuilder();

    @Override
    public void drawName(String name) {
        drawn.append(name);
    }

    String result() {
        return drawn.toString();
    }
}
