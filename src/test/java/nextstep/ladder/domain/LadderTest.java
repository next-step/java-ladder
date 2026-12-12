package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class LadderTest {

    private static final Players PLAYERS = new Players("pobi,honux,crong,jk");

    @DisplayName("사다리는 입력받은 높이만큼의 줄을 가진다")
    @ParameterizedTest(name = "높이 {0}")
    @ValueSource(ints = {1, 5, 10})
    void heightFollowsInput(int height) {
        Ladder ladder = new Ladder(PLAYERS, height, () -> true);

        assertThat(ladder.lines()).hasSize(height);
    }

    @DisplayName("사다리 높이는 1 이상이어야 한다")
    @ParameterizedTest(name = "높이 {0}")
    @ValueSource(ints = {0, -1})
    void tooLowHeight(int height) {
        assertThatThrownBy(() -> new Ladder(PLAYERS, height, () -> true))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("사다리의 모든 줄은 같은 수의 방향을 가진다")
    @Test
    void allLinesHaveSameWidth() {
        Ladder ladder = new Ladder(PLAYERS, 5, () -> true);

        assertThat(ladder.lines())
                .allSatisfy(line -> assertThat(line.directions()).hasSize(PLAYERS.count()));
    }
}
