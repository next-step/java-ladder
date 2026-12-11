package nextstep.ladder.rungengine;

import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;

public class RandomRungRowGenerator implements RungRowGenerator {

    private final Random random = new Random();

    @Override
    public Set<Integer> generateRow(int width) {
        Set<Integer> rungRow = new LinkedHashSet<>();
        for (int rung = 0; rung < width - 1; rung++) {
            addRungIfPossible(rungRow, rung);
        }
        if (rungRow.isEmpty()) {
            rungRow.add(random.nextInt(width - 1));
        }
        return rungRow;
    }

    private void addRungIfPossible(Set<Integer> rungRow, int rung) {
        if (rungRow.contains(rung - 1)) {
            return;
        }
        if (random.nextBoolean()) {
            rungRow.add(rung);
        }
    }
}
