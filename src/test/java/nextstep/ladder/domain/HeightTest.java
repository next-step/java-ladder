package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class HeightTest {

    @Test
    @DisplayName("높이만큼 Line을 생성한다")
    void generateLines() {
        Height height = new Height(3);
        Line line = new Line(true);

        assertThat(height.generateLines(() -> line)).containsExactly(line, line, line);
    }

    @Test
    @DisplayName("최소 높이 1로 생성할 수 있다")
    void createWithMinimumValue() {
        assertThatCode(() -> new Height(1))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    @DisplayName("높이가 1 미만이면 예외가 발생한다")
    void createWithValueLessThanMinimum(int value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Height(value));
    }
}