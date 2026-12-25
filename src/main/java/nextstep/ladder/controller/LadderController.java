package nextstep.ladder.controller;

import nextstep.ladder.engine.LadderGame;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.LadderView;
import nextstep.ladder.view.ResultView;

import java.util.Map;

public class LadderController {

    private static final String ALL = "all";

    private final LadderGame game;

    public LadderController(LadderGame game) {
        this.game = game;
    }

    public void run() {
        LadderView.printLadder(game);
        show(game.play());
    }

    private static void show(Map<String, String> result) {
        String target = InputView.readTarget();
        while (!ALL.equals(target)) {
            ResultView.printPrize(prizeOf(result, target));
            target = InputView.readTarget();
        }
        ResultView.printAll(result);
    }

    private static String prizeOf(Map<String, String> result, String name) {
        String prize = result.get(name);
        if (prize == null) {
            throw new IllegalArgumentException("참여하지 않은 이름이다: " + name);
        }
        return prize;
    }
}
