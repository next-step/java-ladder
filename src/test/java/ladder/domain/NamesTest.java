package ladder.domain;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class NamesTest {

	@Test
	void 쉼표로_구분된_문자열로_참여자들을_만든다() {
		Names names = new Names("pobi,honux,crong,jk");

		assertThat(names.getValues()).extracting(Name::getValue)
			.containsExactly("pobi", "honux", "crong", "jk");
	}
}
