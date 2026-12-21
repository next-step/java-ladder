package nextstep.ladder.line;

import nextstep.ladder.engine.BridgeStrategy;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;

public class LineLadderEngine implements LadderEngine {

    private final BridgeStrategy bridgeStrategy;

    public LineLadderEngine(BridgeStrategy bridgeStrategy) {
        this.bridgeStrategy = bridgeStrategy;
    }

    @Override
    public LadderGame create(String names, String prizes, int height) {
        return new LineLadderGame(names, prizes, height, bridgeStrategy);
    }
}
