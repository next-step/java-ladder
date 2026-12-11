package nextstep.ladder.bitengine;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;

public class BitLadderEngine implements LadderEngine {

    private static final int MINIMUM_HEIGHT = 1;

    private final Random random = new Random();

    @Override
    public LadderGame create(List<String> names, List<String> prizes, int height) {
        validateHeight(height);
        return new BitLadderGame(names, prizes, generateLadder(names.size(), height));
    }

    private void validateHeight(int height) {
        if (height < MINIMUM_HEIGHT) {
            throw new IllegalArgumentException("사다리 높이는 " + MINIMUM_HEIGHT + " 이상이어야 합니다.");
        }
    }

    private BitLadder generateLadder(int width, int height) {
        List<RungRow> rows = new ArrayList<>();
        for (int row = 0; row < height; row++) {
            rows.add(new RungRow(generateRungs(width - 1), width - 1));
        }
        return new BitLadder(rows);
    }

    private long generateRungs(int gapCount) {
        long rungs = 0L;
        for (int gap = 0; gap < gapCount; gap++) {
            rungs |= nextRungBit(rungs, gap);
        }
        return rungs;
    }

    private long nextRungBit(long rungs, int gap) {
        boolean previousConnected = gap > 0 && (rungs & (1L << (gap - 1))) != 0;
        if (previousConnected || !random.nextBoolean()) {
            return 0L;
        }
        return 1L << gap;
    }
}