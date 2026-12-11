package nextstep.ladder.factory;

import nextstep.ladder.domainengine.DomainLadderEngine;
import nextstep.ladder.engine.LadderEngine;

public class LadderEngineFactory {

    private LadderEngineFactory() {
    }

    public static LadderEngine ladderEngine() {
        return new DomainLadderEngine();
    }
}