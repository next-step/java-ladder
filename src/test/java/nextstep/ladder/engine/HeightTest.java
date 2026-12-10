package nextstep.ladder.engine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class HeightTest {

    @DisplayName("1 이상으로 높이를 만들 수 있다. (1, 5 → 성공)")
    @ParameterizedTest
    @ValueSource(ints = {1, 5})
    public void test_1(int height) {
        assertThatCode(() -> new Height(height))
                .doesNotThrowAnyException();
    }

    @DisplayName("1보다 작으면 예외 (0, -1 → 실패) (직접 정한 부분)")
    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    public void test_2(int height) {
        assertThatThrownBy(() -> new Height(height))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("높이 수를 알려 준다. (5 → 5)")
    @Test
    public void test_3() {
        assertThat(new Height(5).count()).isEqualTo(5);
    }
}
