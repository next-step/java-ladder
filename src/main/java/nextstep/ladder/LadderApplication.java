package nextstep.ladder;

import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.LadderGame;
import nextstep.ladder.domain.LadderResult;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Names;
import nextstep.ladder.domain.Participants;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.domain.RandomLineStrategy;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

public class LadderApplication {

    private static final String ALL = "all";

    public static void main(String[] args) {
        Participants participants = readParticipants(readNames());
        Height height = readHeight();
        LadderGame ladderGame = new LadderGame(participants, height, new RandomLineStrategy());
        ResultView.viewLadder(ladderGame.shape());
        viewResults(ladderGame.play());
    }

    private static void viewResults(LadderResult ladderResult) {
        String name = InputView.readPlayerName();
        while (!ALL.equals(name)) {
            viewPlayerResult(ladderResult, name);
            name = InputView.readPlayerName();
        }
        ResultView.viewResults(ladderResult.toPlayerResults());
    }

    private static void viewPlayerResult(LadderResult ladderResult, String name) {
        try {
            ResultView.viewResult(ladderResult.toPlayerResult(new Name(name)));
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
        }
    }

    private static Names readNames() {
        try {
            return new Names(InputView.readNames());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readNames();
        }
    }

    private static Participants readParticipants(Names names) {
        try {
            return new Participants(names, new Prizes(InputView.readPrizes()));
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readParticipants(names);
        }
    }

    private static Height readHeight() {
        try {
            return new Height(InputView.readHeight());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readHeight();
        }
    }
}
