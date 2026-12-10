package nextstep.ladder.engine;

import java.util.Random;

public class RandomLineStrategy implements LineStrategy {

    private final Random random = new Random();

    @Override
    public boolean canDraw() {
        return random.nextBoolean();
    }
}
