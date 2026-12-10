package nextstep.ladder;

import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.PersonNames;
import nextstep.ladder.domain.RandomRungStrategy;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.OutputView;

public class LadderApplication {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        PersonNames names = new PersonNames(inputView.readPersonNames());
        Height height = new Height(inputView.readHeight());
        Ladder ladder = new Ladder(names, height, new RandomRungStrategy());

        outputView.printResultHeader();
        ladder.draw(outputView);
    }
}
