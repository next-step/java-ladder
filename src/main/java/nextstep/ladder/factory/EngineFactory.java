package nextstep.ladder.factory;

import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.enginecore.RandomLineGenerator;
import nextstep.ladder.lineengine.LineLadderEngine;

public class EngineFactory {

    private EngineFactory() {
    }

    public static LadderEngine create() {
        // 엔진 교체 시 이 한 곳만 수정한다. 예: new RungLadderEngine(new RandomLineGenerator())
        return new LineLadderEngine(new RandomLineGenerator());
    }
}