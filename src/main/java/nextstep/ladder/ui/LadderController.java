package nextstep.ladder.ui;

import java.util.Arrays;
import java.util.List;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;

public class LadderController {

    private static final String INPUT_DELIMITER = ",";
    private static final String ALL_TARGET = "all";

    private final LadderEngine ladderEngine;

    public LadderController(LadderEngine ladderEngine) {
        this.ladderEngine = ladderEngine;
    }

    public void run() {
        List<String> names = readValues(InputView.readParticipantNames());
        List<String> prizes = readValues(InputView.readPrizes());
        int height = InputView.readMaximumHeight();
        LadderGame ladderGame = ladderEngine.create(names, prizes, height);
        ResultView.printLadder(ladderGame);
        showResults(ladderGame);
    }

    private List<String> readValues(String input) {
        return Arrays.stream(input.split(INPUT_DELIMITER)).toList();
    }

    private void showResults(LadderGame ladderGame) {
        while (true) {
            String target = InputView.readResultTarget();
            if (ALL_TARGET.equals(target)) {
                ResultView.printAllResults(ladderGame.allResults());
                return;
            }
            printSingleResult(ladderGame, target);
        }
    }

    private void printSingleResult(LadderGame ladderGame, String target) {
        try {
            ResultView.printPrize(ladderGame.prizeOf(target));
        } catch (IllegalArgumentException exception) {
            ResultView.printError(exception.getMessage());
        }
    }
}