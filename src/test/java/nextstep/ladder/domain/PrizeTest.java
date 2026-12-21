package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class PrizeTest {

    @DisplayName("상품이 비어 있으면 예외가 발생한다")
    @ParameterizedTest(name = "\"{0}\" 이면 예외")
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void blank(String value) {
        assertThatThrownBy(() -> new Prize(value))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
