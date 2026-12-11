package nextstep.ladder.lineengine;

import static nextstep.ladder.lineengine.Point.CONNECTED;
import static nextstep.ladder.lineengine.Point.DISCONNECTED;
import static org.assertj.core.api.Assertions.assertThat;

import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.LadderShape;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Position;
import nextstep.ladder.enginecore.RowShape;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LineLadderTest {

    @Test
    @DisplayName("높이만큼의 Line을 가진 사다리를 생성한다")
    void create() {
        Participants participants = new Participants("pobi,honux,crong,jk");

        LineLadder ladder = new LineLadder(new Height(3), participants, () -> CONNECTED);

        Line expectedLine = new Line(CONNECTED, DISCONNECTED, CONNECTED);
        assertThat(ladder).isEqualTo(new LineLadder(expectedLine, expectedLine, expectedLine));
    }

    @ParameterizedTest
    @CsvSource({"0,2", "1,0", "2,3", "3,1"})
    @DisplayName("시작 위치에서 모든 Line의 이동을 차례로 적용해 도착 위치를 반환한다")
    void climb(int startPosition, int expectedPosition) {
        // |-----|     |-----|
        // |     |-----|     |
        LineLadder ladder = new LineLadder(
                new Line(CONNECTED, DISCONNECTED, CONNECTED),
                new Line(DISCONNECTED, CONNECTED, DISCONNECTED));

        assertThat(ladder.climb(new Position(startPosition))).isEqualTo(new Position(expectedPosition));
    }

    @Test
    @DisplayName("모든 시작 위치의 도착 위치를 EndPositions로 반환한다")
    void endPositions() {
        LineLadder ladder = new LineLadder(
                new Line(CONNECTED, DISCONNECTED, CONNECTED),
                new Line(DISCONNECTED, CONNECTED, DISCONNECTED));

        assertThat(ladder.endPositions()).isEqualTo(new EndPositions(2, 0, 3, 1));
    }

    @Test
    @DisplayName("렌더링용 사다리 모양을 반환한다")
    void render() {
        LineLadder ladder = new LineLadder(
                new Line(CONNECTED, DISCONNECTED, CONNECTED),
                new Line(DISCONNECTED, CONNECTED, DISCONNECTED));

        assertThat(ladder.render()).isEqualTo(new LadderShape(
                new RowShape(true, false, true),
                new RowShape(false, true, false)));
    }
}
