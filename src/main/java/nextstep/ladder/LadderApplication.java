package nextstep.ladder;

import nextstep.ladder.controller.LadderController;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.line.LineLadderEngine;

public class LadderApplication {

    public static void main(String[] args) {
        LadderEngine ladderEngine = new LineLadderEngine(new RandomBridgeStrategy());
        LadderController ladderController = new LadderController(ladderEngine);
        ladderController.run();
    }
}
