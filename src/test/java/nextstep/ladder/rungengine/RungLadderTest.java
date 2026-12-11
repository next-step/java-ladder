package nextstep.ladder.rungengine;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.Set;
import nextstep.ladder.enginecore.EndPositions;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.Position;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RungLadderTest {

    @Test
    @DisplayName("가로선이 있으면 좌우로 이동하며 내려간다")
    void climb() {
        RungLadder ladder = new RungLadder(3, List.of(Set.of(0), Set.of(1)));

        assertThat(ladder.climb(new Position(0))).isEqualTo(new Position(2));
        assertThat(ladder.climb(new Position(1))).isEqualTo(new Position(0));
        assertThat(ladder.climb(new Position(2))).isEqualTo(new Position(1));
    }

    @Test
    @DisplayName("가로선이 연속으로 겹치면 예외가 발생한다")
    void createWithOverlappedRungs() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new RungLadder(3, List.of(Set.of(0, 1))));
    }

    @Test
    @DisplayName("모든 시작 위치의 도착 위치를 구한다")
    void endPositions() {
        RungLadder ladder = new RungLadder(3, List.of(Set.of(0), Set.of(1)));

        assertThat(ladder.endPositions()).isEqualTo(new EndPositions(2, 0, 1));
    }

    @Test
    @DisplayName("렌더링용 가로선 배치를 반환한다")
    void renderRows() {
        RungLadder ladder = new RungLadder(new Height(2), 3, width -> Set.of(0));

        assertThat(ladder.renderRows()).containsExactly(
                List.of(true, false),
                List.of(true, false));
    }
}
