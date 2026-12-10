package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LadderTest {

    @Test
    @DisplayName("이름 목록과 Lines로 만들 수 있다")
    void 이름_목록과_Lines로_만들_수_있다() {
        PersonNames names = new PersonNames("pobi,honux");
        Lines lines = new Lines(List.of(new Line(List.of(Rung.CONNECTED))));

        assertThatCode(() -> new Ladder(names, lines)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("이름 목록, 높이, strategy로 만들 수 있다")
    void 이름_목록_높이_strategy로_만들_수_있다() {
        PersonNames names = new PersonNames("pobi,honux,crong");
        Height height = new Height(3);

        assertThatCode(() -> new Ladder(names, height, new FixedRungStrategy(Rung.DISCONNECTED)))
                .doesNotThrowAnyException();
    }
}
