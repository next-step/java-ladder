package nextstep.ladder.lineengine;

public enum Point {

    CONNECTED,
    DISCONNECTED;

    public boolean isConnected() {
        return this == CONNECTED;
    }

    public static Point of(boolean connected) {
        if (connected) {
            return CONNECTED;
        }
        return DISCONNECTED;
    }
}