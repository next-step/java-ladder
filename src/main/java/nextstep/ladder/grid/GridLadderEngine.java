package nextstep.ladder.grid;

import java.util.List;

import nextstep.ladder.engine.BridgeStrategy;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;

public class GridLadderEngine implements LadderEngine {

    private final BridgeStrategy bridgeStrategy;

    public GridLadderEngine(BridgeStrategy bridgeStrategy) {
        this.bridgeStrategy = bridgeStrategy;
    }

    @Override
    public LadderGame create(List<String> names, List<String> prizes, int height) {
        return new GridLadderGame(names, prizes, height, bridgeStrategy);
    }
}
