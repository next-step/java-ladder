package nextstep.ladder;

import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.LadderGame;
import nextstep.ladder.domain.Names;
import nextstep.ladder.domain.RandomLineStrategy;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

public class LadderApplication {

    public static void main(String[] args) {
        Names names = readNames();
        Height height = readHeight();
        LadderGame ladderGame = new LadderGame(names, height, new RandomLineStrategy());
        ResultView.viewLadder(ladderGame.shape());
    }

    private static Names readNames() {
        try {
            return new Names(InputView.readNames());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readNames();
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
