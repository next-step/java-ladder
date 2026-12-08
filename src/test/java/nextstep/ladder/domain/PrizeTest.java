package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PrizeTest {

    @DisplayName("1~5글자로 실행 결과를 만들 수 있다. (꽝, 5000, 10000 → 성공)")
    @ParameterizedTest
    @ValueSource(strings = {"꽝", "5000", "10000"})
    public void test_1(String prize) {
        assertThatCode(() -> new Prize(prize))
                .doesNotThrowAnyException();
    }

    @DisplayName("5글자를 넘으면 예외 (100000 → 실패) (직접 정한 부분)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Prize("100000"))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("비어 있거나 공백뿐이거나 null이면 예외 (\"\", \"  \", null → 실패) (직접 정한 부분)")
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  "})
    public void test_3(String prize) {
        assertThatThrownBy(() -> new Prize(prize))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("앞뒤 공백을 제거한다. (\" 꽝 \" → 꽝) (직접 정한 부분)")
    @Test
    public void test_4() {
        assertThat(new Prize(" 꽝 ")).hasToString("꽝");
    }

    @DisplayName("실행 결과를 문자열로 바꿀 수 있다. (5000 → \"5000\")")
    @Test
    public void test_5() {
        assertThat(new Prize("5000")).hasToString("5000");
    }

    @DisplayName("값이 같은 실행 결과는 같다. (꽝 과 \" 꽝 \" → 같음 / 꽝 과 5000 → 다름)")
    @Test
    public void test_6() {
        assertThat(new Prize("꽝")).isEqualTo(new Prize(" 꽝 "));
        assertThat(new Prize("꽝")).isNotEqualTo(new Prize("5000"));
    }
}
