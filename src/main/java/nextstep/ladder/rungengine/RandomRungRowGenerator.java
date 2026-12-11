package nextstep.ladder.rungengine;

import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;

public class RandomRungRowGenerator implements RungRowGenerator {

    private final Random random = new Random();

    @Override
    public RungRow generateRow(int width) {
        Set<Integer> rungs = new LinkedHashSet<>();
        for (int rung = 0; rung < width - 1; rung++) {
            addRungIfPossible(rungs, rung);
        }
        if (rungs.isEmpty()) {
            rungs.add(random.nextInt(width - 1));
        }
        return new RungRow(width, rungs);
    }

    private void addRungIfPossible(Set<Integer> rungs, int rung) {
        if (rungs.contains(rung - 1)) {
            return;
        }
        if (random.nextBoolean()) {
            rungs.add(rung);
        }
    }
}