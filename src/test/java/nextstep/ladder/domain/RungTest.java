package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RungTest {

    @Test
    @DisplayName("연결과 비연결 두 가지 상수가 있다")
    void 연결과_비연결_두_가지_상수가_있다() {
        assertThat(Rung.CONNECTED).isNotNull();
        assertThat(Rung.DISCONNECTED).isNotNull();
        assertThat(Rung.CONNECTED).isNotSameAs(Rung.DISCONNECTED);
    }

    @Test
    @DisplayName("연결이면 canvas에 연결을 그린다")
    void 연결이면_canvas에_연결을_그린다() {
        RecordingCanvas canvas = new RecordingCanvas();

        Rung.CONNECTED.draw(canvas);

        assertThat(canvas.result()).isEqualTo("connected");
    }

    @Test
    @DisplayName("비연결이면 canvas에 비연결을 그린다")
    void 비연결이면_canvas에_비연결을_그린다() {
        RecordingCanvas canvas = new RecordingCanvas();

        Rung.DISCONNECTED.draw(canvas);

        assertThat(canvas.result()).isEqualTo("disconnected");
    }

    @Test
    @DisplayName("연결 다음 Rung은 비연결이다")
    void 연결_다음_Rung은_비연결이다() {
        Rung next = Rung.CONNECTED.next(() -> Rung.CONNECTED);

        assertThat(next).isSameAs(Rung.DISCONNECTED);
    }

    @Test
    @DisplayName("비연결 다음 Rung은 strategy가 정한다")
    void 비연결_다음_Rung은_strategy가_정한다() {
        assertThat(Rung.DISCONNECTED.next(() -> Rung.CONNECTED)).isSameAs(Rung.CONNECTED);
        assertThat(Rung.DISCONNECTED.next(() -> Rung.DISCONNECTED)).isSameAs(Rung.DISCONNECTED);
    }
}
