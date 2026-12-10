package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LineTest {

    @Test
    @DisplayName("Rung 목록으로 만들 수 있다")
    void Rung_목록으로_만들_수_있다() {
        List<Rung> rungs = List.of(Rung.CONNECTED, Rung.DISCONNECTED);

        assertThatCode(() -> new Line(rungs)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("연결된 Rung이 연속되면 만들 수 없다")
    void 연결된_Rung이_연속되면_만들_수_없다() {
        List<Rung> rungs = List.of(Rung.CONNECTED, Rung.CONNECTED);

        assertThatThrownBy(() -> new Line(rungs))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("폭과 strategy로 만들 수 있다")
    void 폭과_strategy로_만들_수_있다() {
        assertThatCode(() -> new Line(5, new FixedRungStrategy(Rung.DISCONNECTED)))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("줄을 시작하고 Rung들을 그리고 줄을 끝낸다")
    void 줄을_시작하고_Rung들을_그리고_줄을_끝낸다() {
        RecordingCanvas canvas = new RecordingCanvas();

        new Line(List.of(Rung.CONNECTED, Rung.DISCONNECTED)).draw(canvas);

        assertThat(canvas.result()).isEqualTo("startLine,connected,disconnected,endLine");
    }

    @Test
    @DisplayName("폭과 strategy로 만든 Line은 연결이 연속되지 않는다")
    void 폭과_strategy로_만든_Line은_연결이_연속되지_않는다() {
        RungStrategy strategy = new RandomRungStrategy();

        assertThatCode(() -> IntStream.range(0, 100).forEach(i -> new Line(10, strategy)))
                .doesNotThrowAnyException();
    }
}
