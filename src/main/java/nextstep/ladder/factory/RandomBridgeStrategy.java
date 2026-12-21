package nextstep.ladder.factory;

import nextstep.ladder.engine.BridgeStrategy;

import java.util.Random;

public class RandomBridgeStrategy implements BridgeStrategy {

    private final Random random = new Random();

    @Override
    public boolean canDraw() {
        return random.nextBoolean();
    }
}
