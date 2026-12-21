package nextstep.ladder.engine;

import java.util.Random;

public class RandomLineStrategy implements BridgeStrategy {

    private final Random random = new Random();

    @Override
    public boolean canDraw() {
        return random.nextBoolean();
    }
}
