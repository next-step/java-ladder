package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PrizeTest {

    @Test
    @DisplayName("실행 결과를 생성하면 앞뒤 공백이 제거된다")
    void create() {
        Prize prize = new Prize(" 5000 ");

        assertThat(prize.value()).isEqualTo("5000");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    @DisplayName("실행 결과가 null이거나 빈 값, 공백이면 예외가 발생한다")
    void createWithBlank(String value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Prize(value));
    }
}
