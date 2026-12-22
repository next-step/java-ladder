package nextstep.ladder.grid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RewardsTest {

    @DisplayName("실행 결과를 입력 순서대로 갖는다. ([꽝, 5000] → [꽝, 5000])")
    @Test
    public void test_1() {
        Rewards rewards = new Rewards(List.of("꽝", "5000"));

        assertThat(rewards.toStrings()).containsExactly("꽝", "5000");
    }

    @DisplayName("실행 결과가 비었거나 5글자를 넘으면 예외 (\"꽝,\", \"꽝,,5000\", \"꽝,123456\" → 실패) (직접 정한 부분, Q22)")
    @ParameterizedTest
    @ValueSource(strings = {"꽝,", "꽝,,5000", "꽝,123456"})
    public void test_2(String rewards) {
        assertThatThrownBy(() -> new Rewards(List.of(rewards.split(",", -1))))
                .isInstanceOf(RuntimeException.class);
    }
}
