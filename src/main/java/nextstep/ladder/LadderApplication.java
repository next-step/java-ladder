package nextstep.ladder;

import nextstep.ladder.controller.LadderController;
import nextstep.ladder.engine.LadderGame;
import nextstep.ladder.view.InputView;

public class LadderApplication {

    public static void main(String[] args) {
        try {
            run();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void run() {
        String names = InputView.readPlayerNames();
        String prizes = InputView.readPrizes();
        int height = InputView.readHeight();

        LadderGame game = LadderGameFactory.create(names, prizes, height);
        new LadderController(game).run();
    }
}
