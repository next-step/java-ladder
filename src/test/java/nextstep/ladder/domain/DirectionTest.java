package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class DirectionTest {

    @DisplayName("좌우로 동시에 갈 수 없다")
    @Test
    void cannotGoBothWays() {
        assertThatThrownBy(() -> new Direction(true, true))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("첫 칸은 왼쪽으로 갈 수 없다")
    @ParameterizedTest(name = "난수가 {0} 이면 오른쪽은 {1}")
    @CsvSource({"true, true", "false, false"})
    void firstCannotGoLeft(boolean generated, boolean right) {
        assertThat(Direction.first(() -> generated)).isEqualTo(new Direction(false, right));
    }

    @DisplayName("직전 칸이 오른쪽으로 가면 이번 칸은 왼쪽으로 가고 오른쪽으로는 가지 않는다")
    @Test
    void nextAfterRight() {
        Direction previous = new Direction(false, true);

        assertThat(previous.next(() -> true)).isEqualTo(new Direction(true, false));
    }

    @DisplayName("직전 칸이 오른쪽으로 가지 않으면 난수가 오른쪽 여부를 정한다")
    @ParameterizedTest(name = "직전이 왼쪽 {0}, 난수 {1} 이면 오른쪽은 {2}")
    @CsvSource({"false, true, true", "false, false, false", "true, true, true", "true, false, false"})
    void nextAfterNotRight(boolean previousLeft, boolean generated, boolean right) {
        Direction previous = new Direction(previousLeft, false);

        assertThat(previous.next(() -> generated)).isEqualTo(new Direction(false, right));
    }

    @DisplayName("마지막 칸은 오른쪽으로 갈 수 없다")
    @ParameterizedTest(name = "직전이 오른쪽 {0} 이면 마지막은 왼쪽 {0}")
    @CsvSource({"true", "false"})
    void lastCannotGoRight(boolean previousRight) {
        Direction previous = new Direction(false, previousRight);

        assertThat(previous.last()).isEqualTo(new Direction(previousRight, false));
    }
}
