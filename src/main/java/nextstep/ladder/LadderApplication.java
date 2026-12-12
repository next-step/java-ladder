package nextstep.ladder;

import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Players;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

import java.util.Random;

public class LadderApplication {

    public static void main(String[] args) {
        Players players = new Players(InputView.readPlayerNames());
        int height = InputView.readHeight();

        Random random = new Random();
        Ladder ladder = new Ladder(players, height, random::nextBoolean);

        ResultView.printResult(players, ladder);
    }
}
