package nextstep.ladder.engine.chain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class LineTest {

    @DisplayName("칸 수는 참여자 수와 같다")
    @ParameterizedTest(name = "참여자 {0}명")
    @ValueSource(ints = {2, 4, 10})
    void sizeFollowsPlayerCount(int count) {
        Line line = new Line(count, () -> true);

        assertThat(line.size()).isEqualTo(count);
    }

    @DisplayName("참여자가 둘보다 적으면 줄을 만들 수 없다")
    @ParameterizedTest(name = "참여자 {0}명")
    @ValueSource(ints = {0, 1})
    void tooFewPlayers(int count) {
        assertThatThrownBy(() -> new Line(count, () -> true))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("발판은 한 칸 걸러 하나씩 놓인다")
    @ParameterizedTest(name = "{0}번 칸은 {1}")
    @CsvSource({"0, true", "1, false", "2, true"})
    void rungsDoNotTouch(int column, boolean expected) {
        Line line = new Line(4, () -> true);

        assertThat(line.hasRung(column)).isEqualTo(expected);
    }

    @DisplayName("난수가 모두 거짓이면 발판을 놓지 않는다")
    @Test
    void noRungs() {
        Line line = new Line(3, () -> false);

        assertThat(line.hasRung(0)).isFalse();
        assertThat(line.hasRung(1)).isFalse();
    }

    @DisplayName("마지막 사람은 난수가 참이어도 오른쪽으로 가지 않는다")
    @Test
    void lastStaysInRange() {
        Line line = new Line(3, () -> true);

        assertThat(line.move(2)).isEqualTo(2);
    }

    @DisplayName("한 줄을 지나면 자기 자리의 방향만큼 자리가 옮겨진다")
    @ParameterizedTest(name = "{0}번 자리에서 {1}번 자리로")
    @CsvSource({"0, 1", "1, 0", "2, 3", "3, 2"})
    void move(int position, int expected) {
        Line line = new Line(4, () -> true);

        assertThat(line.move(position)).isEqualTo(expected);
    }
}
