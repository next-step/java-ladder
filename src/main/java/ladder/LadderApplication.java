package ladder;

import java.util.Random;

import ladder.domain.Height;
import ladder.domain.Ladder;
import ladder.domain.Names;
import ladder.view.InputView;
import ladder.view.ResultView;

public class LadderApplication {

	public static void main(String[] args) {
		Names names = new Names(InputView.inputNames());
		Height height = new Height(InputView.inputHeight());
		Random random = new Random();
		Ladder ladder = Ladder.create(names.size(), height, random::nextBoolean);
		ResultView.printResult(names, ladder);
	}
}
