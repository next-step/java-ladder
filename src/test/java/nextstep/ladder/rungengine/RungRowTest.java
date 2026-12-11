package nextstep.ladder.rungengine;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.Set;
import nextstep.ladder.enginecore.Position;
import nextstep.ladder.enginecore.RowShape;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RungRowTest {

    @Test
    @DisplayName("오른쪽에 가로대가 있으면 오른쪽으로 이동한다")
    void moveRight() {
        RungRow rungRow = new RungRow(3, Set.of(0));

        assertThat(rungRow.move(new Position(0))).isEqualTo(new Position(1));
    }

    @Test
    @DisplayName("왼쪽에 가로대가 있으면 왼쪽으로 이동한다")
    void moveLeft() {
        RungRow rungRow = new RungRow(3, Set.of(0));

        assertThat(rungRow.move(new Position(1))).isEqualTo(new Position(0));
    }

    @Test
    @DisplayName("양쪽에 가로대가 없으면 제자리에 머문다")
    void stay() {
        RungRow rungRow = new RungRow(3, Set.of(0));

        assertThat(rungRow.move(new Position(2))).isEqualTo(new Position(2));
    }

    @Test
    @DisplayName("가로대가 연속으로 겹치면 예외가 발생한다")
    void createWithOverlappedRungs() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new RungRow(3, Set.of(0, 1)));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 2})
    @DisplayName("가로대가 유효 범위(0 이상 너비-2 이하)를 벗어나면 예외가 발생한다")
    void createWithOutOfRangeRung(int rung) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new RungRow(3, Set.of(rung)));
    }

    @Test
    @DisplayName("렌더링용 가로대 배치를 반환한다")
    void render() {
        RungRow rungRow = new RungRow(4, Set.of(0, 2));

        assertThat(rungRow.render()).isEqualTo(new RowShape(true, false, true));
    }
}