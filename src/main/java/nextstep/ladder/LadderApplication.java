package nextstep.ladder;

import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Players;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.domain.RandomRungGenerator;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.LadderView;

public class LadderApplication {

    public static void main(String[] args) {
        try {
            run();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void run() {
        Players players = new Players(InputView.readPlayerNames());
        Prizes prizes = new Prizes(InputView.readPrizes());
        Height height = new Height(InputView.readHeight());

        Ladder ladder = new Ladder(players, height, new RandomRungGenerator());

        LadderView.printLadder(players, ladder, prizes);
    }
}
