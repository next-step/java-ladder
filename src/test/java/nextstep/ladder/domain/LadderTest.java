package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class LadderTest {

    private static final Players PLAYERS = new Players("pobi,honux,crong,jk");

    @DisplayName("사다리는 입력받은 높이만큼의 줄을 가진다")
    @ParameterizedTest(name = "높이 {0}")
    @ValueSource(ints = {1, 5, 10})
    void heightFollowsInput(int height) {
        Ladder ladder = new Ladder(PLAYERS, new Height(height), () -> true);

        assertThat(ladder.lines()).hasSize(height);
    }

    @DisplayName("사다리의 모든 줄은 같은 수의 방향을 가진다")
    @Test
    void allLinesHaveSameWidth() {
        Ladder ladder = new Ladder(PLAYERS, new Height(5), () -> true);

        assertThat(ladder.lines())
                .allSatisfy(line -> assertThat(line.directions()).hasSize(PLAYERS.count()));
    }
    @DisplayName("사다리를 끝까지 타면 출발 자리마다 도착 자리가 나온다")
    @ParameterizedTest(name = "{0}번에서 출발하면 {1}번에 도착한다")
    @CsvSource({"0, 1", "1, 0", "2, 3", "3, 2"})
    void ride(int start, int expected) {
        Ladder ladder = new Ladder(PLAYERS, new Height(1), () -> true);

        assertThat(ladder.ride(start)).isEqualTo(expected);
    }

    @DisplayName("같은 줄을 두 번 타면 제자리로 돌아온다")
    @ParameterizedTest(name = "{0}번에서 출발하면 {0}번에 도착한다")
    @ValueSource(ints = {0, 1, 2, 3})
    void rideTwice(int start) {
        Ladder ladder = new Ladder(PLAYERS, new Height(2), () -> true);

        assertThat(ladder.ride(start)).isEqualTo(start);
    }
    @DisplayName("발판이 없는 사다리를 타면 제자리에 도착한다")
    @ParameterizedTest(name = "{0}번에서 출발하면 {0}번에 도착한다")
    @ValueSource(ints = {0, 1, 2, 3})
    void rideWithoutRungs(int start) {
        Ladder ladder = new Ladder(PLAYERS, new Height(5), () -> false);

        assertThat(ladder.ride(start)).isEqualTo(start);
    }
    @DisplayName("이름 문자열과 높이로도 사다리를 만든다")
    @Test
    void createFromNames() {
        Ladder ladder = new Ladder("pobi,honux,crong,jk", 5, () -> true);

        assertThat(ladder.lines()).hasSize(5);
        assertThat(ladder.lines()).allSatisfy(line -> assertThat(line.size()).isEqualTo(4));
    }
}
