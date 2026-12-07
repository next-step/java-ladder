package ladder.domain;

import static org.assertj.core.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

public class LineTest {

	@Test
	void 가로_라인이_이웃해_겹치면_예외를_발생한다() {
		assertThatThrownBy(() -> new Line(List.of(true, true, false)))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void 겹치지_않는_가로_라인으로_한_줄을_만든다() {
		Line line = new Line(List.of(true, false, true));

		assertThat(line.getPoints()).containsExactly(true, false, true);
	}
}
