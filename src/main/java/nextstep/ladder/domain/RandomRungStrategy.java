package nextstep.ladder.domain;

import java.util.concurrent.ThreadLocalRandom;

public class RandomRungStrategy implements RungStrategy {

    @Override
    public Rung rung() {
        if (ThreadLocalRandom.current().nextBoolean()) {
            return Rung.CONNECTED;
        }
        return Rung.DISCONNECTED;
    }
}
