package nextstep.ladder;

import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.factory.EngineFactory;
import nextstep.ladder.ui.LadderController;

public class LadderApplication {

    public static void main(String[] args) {
        LadderEngine ladderEngine = EngineFactory.create();
        LadderController ladderController = new LadderController(ladderEngine);
        ladderController.run();
    }
}