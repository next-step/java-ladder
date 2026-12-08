package ladder;

import java.util.Random;
import java.util.function.Supplier;

import ladder.domain.Height;
import ladder.domain.Ladder;
import ladder.domain.Names;
import ladder.view.InputView;
import ladder.view.ResultView;

public class LadderApplication {

	public static void main(String[] args) {
		Names names = retry(() -> new Names(InputView.inputNames()));
		Height height = retry(() -> new Height(InputView.inputHeight()));
		Random random = new Random();
		Ladder ladder = Ladder.create(names.size(), height, random::nextBoolean);
		ResultView.printResult(names, ladder);
	}

	private static <T> T retry(Supplier<T> input) {
		try {
			return input.get();
		} catch (NumberFormatException exception) {
			ResultView.printError("숫자를 입력해 주세요.");
			return retry(input);
		} catch (IllegalArgumentException exception) {
			ResultView.printError(exception.getMessage());
			return retry(input);
		}
	}
}
