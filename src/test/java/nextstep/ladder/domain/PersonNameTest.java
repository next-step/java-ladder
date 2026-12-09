package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThatCode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PersonNameTest {

    @Test
    @DisplayName("1~5글자 이름으로 만들 수 있다")
    void 한글자부터_다섯글자_이름으로_만들_수_있다() {
        assertThatCode(() -> new PersonName("a")).doesNotThrowAnyException();
        assertThatCode(() -> new PersonName("pobi")).doesNotThrowAnyException();
        assertThatCode(() -> new PersonName("honux")).doesNotThrowAnyException();
    }
}
