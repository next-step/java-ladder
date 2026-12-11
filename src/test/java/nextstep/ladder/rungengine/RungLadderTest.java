package nextstep.ladder.rungengine;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Set;
import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.LadderShape;
import nextstep.ladder.enginecore.Position;
import nextstep.ladder.enginecore.RowShape;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RungLadderTest {

    @Test
    @DisplayName("가로대가 있으면 좌우로 이동하며 내려간다")
    void climb() {
        RungLadder ladder = new RungLadder(3, List.of(
                new RungRow(3, Set.of(0)),
                new RungRow(3, Set.of(1))));

        assertThat(ladder.climb(new Position(0))).isEqualTo(new Position(2));
        assertThat(ladder.climb(new Position(1))).isEqualTo(new Position(0));
        assertThat(ladder.climb(new Position(2))).isEqualTo(new Position(1));
    }

    @Test
    @DisplayName("모든 시작 위치의 도착 위치를 구한다")
    void endPositions() {
        RungLadder ladder = new RungLadder(3, List.of(
                new RungRow(3, Set.of(0)),
                new RungRow(3, Set.of(1))));

        assertThat(ladder.endPositions()).isEqualTo(new EndPositions(2, 0, 1));
    }

    @Test
    @DisplayName("높이만큼의 RungRow를 가진 사다리를 생성한다")
    void createWithGenerator() {
        RungLadder ladder = new RungLadder(new Height(2), 3, width -> new RungRow(width, Set.of(0)));

        RungRow expectedRow = new RungRow(3, Set.of(0));
        assertThat(ladder).isEqualTo(new RungLadder(3, List.of(expectedRow, expectedRow)));
    }

    @Test
    @DisplayName("렌더링용 사다리 모양을 반환한다")
    void render() {
        RungLadder ladder = new RungLadder(new Height(2), 3, width -> new RungRow(width, Set.of(0)));

        assertThat(ladder.render()).isEqualTo(new LadderShape(
                new RowShape(true, false),
                new RowShape(true, false)));
    }
}