package nextstep.ladder.line;

import java.util.List;

import nextstep.ladder.engine.BridgeStrategy;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;

public class LineLadderEngine implements LadderEngine {

    private final BridgeStrategy bridgeStrategy;

    public LineLadderEngine(BridgeStrategy bridgeStrategy) {
        this.bridgeStrategy = bridgeStrategy;
    }

    @Override
    public LadderGame create(List<String> names, List<String> prizes, int height) {
        return new LineLadderGame(names, prizes, height, bridgeStrategy);
    }
}
