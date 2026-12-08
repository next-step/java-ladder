package ladder.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class HeightTest {

	@Test
	void 높이가_1보다_작으면_예외를_발생한다() {
		assertThatThrownBy(() -> new Height(0))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
