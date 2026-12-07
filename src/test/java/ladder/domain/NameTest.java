package ladder.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class NameTest {

	@Test
	void 다섯글자_이하_이름을_만든다() {
		assertThat(new Name("pobi").getValue()).isEqualTo("pobi");
	}
}
