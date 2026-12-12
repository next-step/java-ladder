package nextstep.ladder.domain;

import java.util.Random;
import java.util.function.BooleanSupplier;

public class RandomRungGenerator implements BooleanSupplier {

    private final Random random = new Random();

    @Override
    public boolean getAsBoolean() {
        return random.nextBoolean();
    }
}
