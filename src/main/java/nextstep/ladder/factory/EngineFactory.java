package nextstep.ladder.factory;

import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.enginecore.CoreLadderEngine;
import nextstep.ladder.lineengine.LineLadder;
import nextstep.ladder.lineengine.RandomLineGenerator;

public class EngineFactory {

    private EngineFactory() {
    }

    public static LadderEngine create() {
        // 엔진 교체 시 이 한 곳만 수정한다.
        // 예: (height, participants) -> new RungLadder(height, participants.count(), new RandomRungRowGenerator())
        return new CoreLadderEngine((height, participants) ->
                new LineLadder(height, participants, new RandomLineGenerator()));
    }
}
