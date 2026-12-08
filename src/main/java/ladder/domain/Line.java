package ladder.domain;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Line {

	private final List<Boolean> points;

	public Line(List<Boolean> points) {
		if (hasOverlap(points)) {
			throw new IllegalArgumentException("가로 라인은 겹칠 수 없습니다.");
		}
		this.points = List.copyOf(points);
	}

	public static Line create(int countOfPerson, LineStrategy strategy) {
		return new Line(Stream.iterate(strategy.draw(), previous -> !previous && strategy.draw())
			.limit(countOfPerson - 1)
			.toList());
	}

	public List<Boolean> getPoints() {
		return points;
	}

	private static boolean hasOverlap(List<Boolean> points) {
		return IntStream.range(1, points.size())
			.anyMatch(index -> points.get(index - 1) && points.get(index));
	}
}
