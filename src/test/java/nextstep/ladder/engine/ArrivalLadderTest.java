package nextstep.ladder.engine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ArrivalLadderTest {

    @DisplayName("폭·높이·전략으로 만들 수 있다. (폭 3, 높이 2, 항상 false 전략 → 폭 3, 0 → 0 / 1 → 1 / 2 → 2)")
    @Test
    public void test_1() {
        ArrivalLadder ladder = new ArrivalLadder(3, new Height(2), () -> false);

        assertThat(ladder.width()).isEqualTo(3);
        assertThat(ladder.move(0)).isEqualTo(0);
        assertThat(ladder.move(1)).isEqualTo(1);
        assertThat(ladder.move(2)).isEqualTo(2);
    }

    @DisplayName("폭 밖의 위치면 예외 (폭 3 사다리: -1, 3 → 실패) (직접 정한 부분, Q26)")
    @ParameterizedTest
    @ValueSource(ints = {-1, 3})
    public void test_2(int position) {
        ArrivalLadder ladder = new ArrivalLadder(3, new Height(2), () -> false);

        assertThatThrownBy(() -> ladder.move(position))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("위치는 0 이상 3 미만");
    }
}
