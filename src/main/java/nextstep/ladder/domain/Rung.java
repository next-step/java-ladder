package nextstep.ladder.domain;

public class Rung {

    public static final Rung CONNECTED = new Rung(true);
    public static final Rung DISCONNECTED = new Rung(false);

    private final boolean connected;

    private Rung(boolean connected) {
        this.connected = connected;
    }

    public Rung next(RungStrategy strategy) {
        return DISCONNECTED;
    }

    public void draw(LadderCanvas canvas) {
        if (connected) {
            canvas.drawConnected();
            return;
        }
        canvas.drawDisconnected();
    }
}
