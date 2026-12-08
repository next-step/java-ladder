package ladder.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class LadderTest {

	@Test
	void 높이만큼_줄을_가진_사다리를_생성한다() {
		Ladder ladder = Ladder.create(4, new Height(5), () -> false);

		assertThat(ladder.getLines()).hasSize(5)
			.allSatisfy(line -> assertThat(line.getPoints()).hasSize(3));
	}
}
