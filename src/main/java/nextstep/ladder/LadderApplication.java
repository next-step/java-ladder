package nextstep.ladder;

import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.PersonNames;
import nextstep.ladder.domain.RandomRungStrategy;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.OutputView;

public class LadderApplication {

    public static void main(String[] args) {
        OutputView outputView = new OutputView();

        PersonNames names = new PersonNames(InputView.readPersonNames());
        Height height = new Height(InputView.readHeight());
        Ladder ladder = new Ladder(names, height, new RandomRungStrategy());

        outputView.printResultHeader();
        ladder.draw(outputView);
    }
}
