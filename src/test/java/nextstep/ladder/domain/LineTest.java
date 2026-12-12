package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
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
}
