package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class HeightTest {

    @DisplayName("사다리 높이는 1 이상이어야 한다")
    @ParameterizedTest(name = "높이 {0}")
    @ValueSource(ints = {0, -1})
    void tooLow(int value) {
        assertThatThrownBy(() -> new Height(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("높이는 1부터 쓸 수 있다")
    @ParameterizedTest(name = "높이 {0}")
    @ValueSource(ints = {1, 5, 100})
    void value(int value) {
        assertThat(new Height(value).value()).isEqualTo(value);
    }
}
