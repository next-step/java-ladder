package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class LineTest {

    @DisplayName("방향 수는 참여자 수와 같다")
    @ParameterizedTest(name = "참여자 {0}명")
    @ValueSource(ints = {2, 4, 10})
    void sizeFollowsPlayerCount(int count) {
        Line line = new Line(count, () -> true);

        assertThat(line.directions()).hasSize(count);
    }

    @DisplayName("참여자가 둘보다 적으면 줄을 만들 수 없다")
    @ParameterizedTest(name = "참여자 {0}명")
    @ValueSource(ints = {0, 1})
    void tooFewPlayers(int count) {
        assertThatThrownBy(() -> new Line(count, () -> true))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("첫 칸부터 마지막 칸까지 방향을 이어 만든다")
    @Test
    void chainsDirections() {
        Line line = new Line(4, () -> true);

        assertThat(line.directions()).containsExactly(
                Direction.RIGHT,
                Direction.LEFT,
                Direction.RIGHT,
                Direction.LEFT);
    }

    @DisplayName("난수가 모두 거짓이면 어디로도 가지 않는다")
    @Test
    void chainsWithoutRungs() {
        Line line = new Line(3, () -> false);

        assertThat(line.directions()).containsOnly(Direction.STRAIGHT);
    }

    @DisplayName("난수가 참이어도 마지막 칸에는 오른쪽 발판을 놓지 않는다")
    @Test
    void lastHasNoRung() {
        Line line = new Line(3, () -> true);

        assertThat(line.directions()).containsExactly(
                Direction.RIGHT,
                Direction.LEFT,
                Direction.STRAIGHT);
    }
    @DisplayName("한 줄을 지나면 자기 자리의 방향만큼 자리가 옮겨진다")
    @ParameterizedTest(name = "{0}번 자리에서 {1}번 자리로")
    @CsvSource({"0, 1", "1, 0", "2, 3", "3, 2"})
    void move(int position, int expected) {
        Line line = new Line(4, () -> true);

        assertThat(line.move(position)).isEqualTo(expected);
    }
}
