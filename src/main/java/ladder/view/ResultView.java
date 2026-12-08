package ladder.view;

import java.util.stream.Collectors;

import ladder.domain.Ladder;
import ladder.domain.Line;
import ladder.domain.Names;

public class ResultView {

	private static final String NAME_FORMAT = "%5s";
	private static final String LINE_START = "    |";
	private static final String FILLED = "-----|";
	private static final String EMPTY = "     |";

	public static void printResult(Names names, Ladder ladder) {
		System.out.println();
		System.out.println("실행결과");
		System.out.println();
		printNames(names);
		ladder.getLines().forEach(ResultView::printLine);
	}

	public static void printError(String message) {
		System.out.println("[ERROR] " + message);
	}

	private static void printNames(Names names) {
		System.out.println(names.getValues().stream()
			.map(name -> String.format(NAME_FORMAT, name.getValue()))
			.collect(Collectors.joining(" ")));
	}

	private static void printLine(Line line) {
		System.out.println(line.getPoints().stream()
			.map(point -> point ? FILLED : EMPTY)
			.collect(Collectors.joining("", LINE_START, "")));
	}
}
