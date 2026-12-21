package nextstep.ladder.factory;

import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.line.LineLadderEngine;

public class LadderEngineFactory {

    public LadderEngine engine() {
        return new LineLadderEngine(new RandomBridgeStrategy());
    }
}
