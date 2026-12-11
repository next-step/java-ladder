package nextstep.ladder;

import nextstep.ladder.factory.LadderEngineFactory;
import nextstep.ladder.ui.LadderController;

public class LadderApplication {

    public static void main(String[] args) {
        LadderController ladderController = new LadderController(LadderEngineFactory.ladderEngine());
        ladderController.run();
    }
}