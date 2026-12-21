package nextstep.ladder.controller;

import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;
import nextstep.ladder.engine.LadderResult;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

public class LadderController {

    private static final String ALL = "all";

    private final LadderEngine ladderEngine;

    public LadderController(LadderEngine ladderEngine) {
        this.ladderEngine = ladderEngine;
    }

    public void run() {
        LadderGame ladderGame = createGame();
        ResultView.viewLadder(ladderGame);
        viewResults(ladderGame.play());
    }

    private LadderGame createGame() {
        try {
            return ladderEngine.create(InputView.readNames(), InputView.readPrizes(), InputView.readHeight());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return createGame();
        }
    }

    private void viewResults(LadderResult ladderResult) {
        String name = readPlayerName();
        while (!ALL.equals(name)) {
            viewPlayerResult(ladderResult, name);
            name = readPlayerName();
        }
        ResultView.viewResults(ladderResult.toStrings());
    }

    private String readPlayerName() {
        String name = InputView.readPlayerName();
        return name.strip();
    }

    private void viewPlayerResult(LadderResult ladderResult, String name) {
        try {
            ResultView.viewResult(ladderResult.prizeOf(name));
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
        }
    }
}
