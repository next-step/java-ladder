package ladder.domain;

import java.util.List;
import java.util.stream.Stream;

public class Ladder {

	private final List<Line> lines;

	public Ladder(List<Line> lines) {
		this.lines = List.copyOf(lines);
	}

	public static Ladder create(int countOfPerson, Height height, LineStrategy strategy) {
		return new Ladder(Stream.generate(() -> Line.create(countOfPerson, strategy))
			.limit(height.getValue())
			.toList());
	}

	public List<Line> getLines() {
		return lines;
	}
}
