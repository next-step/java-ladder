package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PositionTest {

    @Test
    @DisplayName("위치를 생성한다")
    void create() {
        Position position = new Position(0);

        assertThat(position.value()).isEqualTo(0);
    }

    @Test
    @DisplayName("위치가 음수면 예외가 발생한다")
    void createWithNegativeValue() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Position(-1));
    }

    @Test
    @DisplayName("왼쪽으로 한 칸 이동한 위치를 반환한다")
    void left() {
        assertThat(new Position(1).left()).isEqualTo(new Position(0));
    }

    @Test
    @DisplayName("오른쪽으로 한 칸 이동한 위치를 반환한다")
    void right() {
        assertThat(new Position(1).right()).isEqualTo(new Position(2));
    }
}
