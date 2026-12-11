package nextstep.ladder.ui;

import java.util.Arrays;
import java.util.List;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderResult;

public class LadderController {

    private static final String ALL_TARGET = "all";
    private static final String INPUT_DELIMITER = ",";

    private final LadderEngine ladderEngine;

    public LadderController(LadderEngine ladderEngine) {
        this.ladderEngine = ladderEngine;
    }

    public void run() {
        List<String> names = splitByComma(InputView.readParticipantNames());
        List<String> prizes = splitByComma(InputView.readPrizes());
        int height = InputView.readMaximumHeight();
        LadderResult ladderResult = ladderEngine.run(names, prizes, height);
        ResultView.printLadder(ladderResult);
        showResults(ladderResult);
    }

    private List<String> splitByComma(String input) {
        return Arrays.asList(input.split(INPUT_DELIMITER));
    }

    private void showResults(LadderResult ladderResult) {
        while (true) {
            String target = InputView.readResultTarget();
            if (ALL_TARGET.equals(target)) {
                ResultView.printAllResults(ladderResult.allResults());
                return;
            }
            printSingleResult(ladderResult, target);
        }
    }

    private void printSingleResult(LadderResult ladderResult, String target) {
        try {
            ResultView.printPrize(ladderResult.prizeOf(target));
        } catch (IllegalArgumentException exception) {
            ResultView.printError(exception.getMessage());
        }
    }
}