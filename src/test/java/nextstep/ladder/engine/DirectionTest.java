package nextstep.ladder.engine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DirectionTest {

    @DisplayName("왼쪽·오른쪽 가로 라인 여부로 방향을 정한다. (true,false → LEFT / false,true → RIGHT / false,false → DOWN) (PR #2446)")
    @Test
    public void test_1() {
        assertThat(Direction.of(true, false)).isEqualTo(Direction.LEFT);
        assertThat(Direction.of(false, true)).isEqualTo(Direction.RIGHT);
        assertThat(Direction.of(false, false)).isEqualTo(Direction.DOWN);
    }

    @DisplayName("양쪽에 가로 라인이 모두 있으면 예외 (true,true → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> Direction.of(true, true))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("방향대로 위치를 옮긴다. (위치 1에서 LEFT → 0, RIGHT → 2, DOWN → 1)")
    @Test
    public void test_3() {
        assertThat(Direction.LEFT.move(1)).isEqualTo(0);
        assertThat(Direction.RIGHT.move(1)).isEqualTo(2);
        assertThat(Direction.DOWN.move(1)).isEqualTo(1);
    }
}
