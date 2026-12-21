package nextstep.ladder;

import nextstep.ladder.controller.LadderController;
import nextstep.ladder.factory.LadderEngineFactory;

public class LadderApplication {

    public static void main(String[] args) {
        LadderController ladderController = new LadderController(new LadderEngineFactory().engine());
        ladderController.run();
    }
}
