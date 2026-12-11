package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RowShapeTest {

    @Test
    @DisplayName("한 줄의 가로 라인 배치를 제공한다")
    void connections() {
        RowShape rowShape = new RowShape(true, false, true);

        assertThat(rowShape.connections()).containsExactly(true, false, true);
    }

    @Test
    @DisplayName("가로 라인이 연속으로 겹친 모양은 생성할 수 없다")
    void createWithOverlappedConnections() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new RowShape(true, true, false));
    }
}
