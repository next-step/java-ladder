package nextstep.ladder.lineengine;

import java.util.Random;

public class RandomLineGenerator implements LineGenerator {

    private final Random random = new Random();

    @Override
    public Point generate() {
        return Point.of(random.nextBoolean());
    }
}