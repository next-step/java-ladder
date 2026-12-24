package nextstep.ladder.engine.chain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.*;

class DirectionTest {

    @DisplayName("첫 칸은 왼쪽으로 갈 수 없다")
    @ParameterizedTest(name = "난수가 {0} 이면 {1}")
    @CsvSource({"true, RIGHT", "false, STRAIGHT"})
    void first(boolean generated, Direction expected) {
        assertThat(Direction.first(() -> generated)).isEqualTo(expected);
    }

    @DisplayName("직전 칸이 오른쪽으로 가면 이번 칸은 왼쪽으로 간다")
    @Test
    void nextAfterRight() {
        assertThat(Direction.RIGHT.next(() -> true)).isEqualTo(Direction.LEFT);
    }

    @DisplayName("직전 칸이 오른쪽으로 가지 않으면 난수가 방향을 정한다")
    @ParameterizedTest(name = "직전이 {0} 이고 난수가 {1} 이면 {2}")
    @CsvSource({"LEFT, true, RIGHT", "LEFT, false, STRAIGHT", "STRAIGHT, true, RIGHT", "STRAIGHT, false, STRAIGHT"})
    void nextAfterNotRight(Direction previous, boolean generated, Direction expected) {
        assertThat(previous.next(() -> generated)).isEqualTo(expected);
    }

    @DisplayName("마지막 칸은 오른쪽으로 갈 수 없다")
    @ParameterizedTest(name = "직전이 {0} 이면 {1}")
    @CsvSource({"RIGHT, LEFT", "LEFT, STRAIGHT", "STRAIGHT, STRAIGHT"})
    void last(Direction previous, Direction expected) {
        assertThat(previous.last()).isEqualTo(expected);
    }

    @DisplayName("방향은 자리를 옮긴다")
    @ParameterizedTest(name = "{0} 이면 {1}번 자리에서 {2}번 자리로")
    @CsvSource({"RIGHT, 0, 1", "LEFT, 1, 0", "STRAIGHT, 2, 2"})
    void move(Direction direction, int position, int expected) {
        assertThat(direction.move(position)).isEqualTo(expected);
    }
}
