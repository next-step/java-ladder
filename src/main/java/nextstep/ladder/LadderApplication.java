package nextstep.ladder;

import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Players;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;
import nextstep.ladder.view.LadderView;

public class LadderApplication {

    private static final String ALL = "all";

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

        GameResult result = GameResult.of(players, ladder, prizes);

        LadderView.printLadder(players, ladder, prizes);
        show(result);
    }

    private static void show(GameResult result) {
        String target = InputView.readTarget();
        while (!ALL.equals(target)) {
            ResultView.printPrize(result.find(new Name(target)));
            target = InputView.readTarget();
        }
        ResultView.printAll(result);
    }
}
