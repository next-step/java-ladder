package nextstep.ladder.grid;

import nextstep.ladder.engine.BridgeStrategy;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;

public class GridLadderEngine implements LadderEngine {

    private final BridgeStrategy bridgeStrategy;

    public GridLadderEngine(BridgeStrategy bridgeStrategy) {
        this.bridgeStrategy = bridgeStrategy;
    }

    @Override
    public LadderGame create(String names, String prizes, int height) {
        return new GridLadderGame(names, prizes, height, bridgeStrategy);
    }
}
