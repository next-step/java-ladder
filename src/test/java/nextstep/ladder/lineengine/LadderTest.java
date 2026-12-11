package nextstep.ladder.lineengine;

import static nextstep.ladder.lineengine.Point.CONNECTED;
import static nextstep.ladder.lineengine.Point.DISCONNECTED;
import static org.assertj.core.api.Assertions.assertThat;

import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Position;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LadderTest {

    @Test
    @DisplayName("높이만큼의 Line을 가진 사다리를 생성한다")
    void create() {
        Participants participants = new Participants("pobi,honux,crong,jk");

        Ladder ladder = new Ladder(new Height(3), participants, () -> CONNECTED);

        Line expectedLine = new Line(CONNECTED, DISCONNECTED, CONNECTED);
        assertThat(ladder).isEqualTo(new Ladder(expectedLine, expectedLine, expectedLine));
    }

    @Test
    @DisplayName("출력을 위해 Line 목록을 제공한다")
    void lines() {
        Line line = new Line(CONNECTED, DISCONNECTED);
        Ladder ladder = new Ladder(line, line);

        assertThat(ladder.lines()).containsExactly(line, line);
    }

    @ParameterizedTest
    @CsvSource({"0,2", "1,0", "2,3", "3,1"})
    @DisplayName("시작 위치에서 모든 Line의 이동을 차례로 적용해 도착 위치를 반환한다")
    void climb(int startPosition, int expectedPosition) {
        // |-----|     |-----|
        // |     |-----|     |
        Ladder ladder = new Ladder(
                new Line(CONNECTED, DISCONNECTED, CONNECTED),
                new Line(DISCONNECTED, CONNECTED, DISCONNECTED));

        assertThat(ladder.climb(new Position(startPosition))).isEqualTo(new Position(expectedPosition));
    }

    @Test
    @DisplayName("모든 시작 위치의 도착 위치를 EndPositions로 반환한다")
    void endPositions() {
        Ladder ladder = new Ladder(
                new Line(CONNECTED, DISCONNECTED, CONNECTED),
                new Line(DISCONNECTED, CONNECTED, DISCONNECTED));

        assertThat(ladder.endPositions(4)).isEqualTo(new EndPositions(2, 0, 3, 1));
    }
}