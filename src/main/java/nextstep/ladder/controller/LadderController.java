package nextstep.ladder.controller;

import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.LineGenerator;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Participants;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

public class LadderController {

    private static final String ALL_TARGET = "all";

    private final LineGenerator lineGenerator;

    public LadderController(LineGenerator lineGenerator) {
        this.lineGenerator = lineGenerator;
    }

    public void run() {
        Participants participants = new Participants(InputView.readParticipantNames());
        Prizes prizes = new Prizes(InputView.readPrizes());
        Height height = new Height(InputView.readMaximumHeight());
        Ladder ladder = new Ladder(height, participants.count(), lineGenerator);
        ResultView.printLadder(participants, ladder, prizes);
        showResults(new GameResult(participants, ladder.play(), prizes));
    }

    private void showResults(GameResult gameResult) {
        while (true) {
            String target = InputView.readResultTarget();
            if (ALL_TARGET.equals(target)) {
                ResultView.printAllResults(gameResult);
                return;
            }
            printSingleResult(gameResult, target);
        }
    }

    private void printSingleResult(GameResult gameResult, String target) {
        try {
            ResultView.printPrize(gameResult.prizeOf(new Name(target)));
        } catch (IllegalArgumentException exception) {
            ResultView.printError(exception.getMessage());
        }
    }
}