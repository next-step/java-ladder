package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class HeightTest {

    @Test
    @DisplayName("사다리 높이를 생성한다")
    void create() {
        Height height = new Height(5);

        assertThat(height.value()).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    @DisplayName("높이가 1 미만이면 예외가 발생한다")
    void createWithValueLessThanMinimum(int value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Height(value));
    }
}