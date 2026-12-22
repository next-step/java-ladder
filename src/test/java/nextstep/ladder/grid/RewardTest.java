package nextstep.ladder.grid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RewardTest {

    @DisplayName("실행 결과가 비었거나 5글자를 넘으면 예외 (\"\" / \"123456\" → 실패) (직접 정한 부분, Q22)")
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "123456"})
    public void test_1(String reward) {
        assertThatThrownBy(() -> new Reward(reward))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("실행 결과를 문자열로 알려 준다. (\"꽝\" → \"꽝\")")
    @Test
    public void test_2() {
        assertThat(new Reward("꽝")).hasToString("꽝");
    }
}
