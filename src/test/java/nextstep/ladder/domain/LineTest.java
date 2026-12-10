package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LineTest {

    @Test
    @DisplayName("Rung 목록으로 만들 수 있다")
    void Rung_목록으로_만들_수_있다() {
        List<Rung> rungs = List.of(Rung.CONNECTED, Rung.DISCONNECTED);

        assertThatCode(() -> new Line(rungs)).doesNotThrowAnyException();
    }
}
