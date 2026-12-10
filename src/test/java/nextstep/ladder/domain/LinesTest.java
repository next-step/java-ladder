package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LinesTest {

    @Test
    @DisplayName("Line 목록으로 만들 수 있다")
    void Line_목록으로_만들_수_있다() {
        List<Line> lines = List.of(
                new Line(List.of(Rung.CONNECTED)),
                new Line(List.of(Rung.DISCONNECTED))
        );

        assertThatCode(() -> new Lines(lines)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("높이와 Line 공급으로 만들 수 있다")
    void 높이와_Line_공급으로_만들_수_있다() {
        Height height = new Height(3);

        assertThatCode(() -> new Lines(height, () -> new Line(List.of(Rung.CONNECTED))))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("높이만큼의 Line을 순서대로 그린다")
    void 높이만큼의_Line을_순서대로_그린다() {
        RecordingCanvas canvas = new RecordingCanvas();
        Lines lines = new Lines(List.of(
                new Line(List.of(Rung.CONNECTED)),
                new Line(List.of(Rung.DISCONNECTED))
        ));

        lines.draw(canvas);

        assertThat(canvas.result())
                .isEqualTo("startLine,connected,endLine,startLine,disconnected,endLine");
    }
}
