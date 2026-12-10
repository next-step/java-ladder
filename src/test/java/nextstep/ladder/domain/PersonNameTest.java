package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PersonNameTest {

    @Test
    @DisplayName("1~5글자 이름으로 만들 수 있다")
    void 한글자부터_다섯글자_이름으로_만들_수_있다() {
        assertThatCode(() -> new PersonName("a")).doesNotThrowAnyException();
        assertThatCode(() -> new PersonName("pobi")).doesNotThrowAnyException();
        assertThatCode(() -> new PersonName("honux")).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("5글자를 넘는 이름은 만들 수 없다")
    void 다섯글자를_넘는_이름은_만들_수_없다() {
        assertThatThrownBy(() -> new PersonName("crong1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 이름은 만들 수 없다")
    void 빈_이름은_만들_수_없다() {
        assertThatThrownBy(() -> new PersonName(""))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름을 canvas에 그린다")
    void 이름을_canvas에_그린다() {
        RecordingCanvas canvas = new RecordingCanvas();

        new PersonName("pobi").draw(canvas);

        assertThat(canvas.result()).isEqualTo("pobi");
    }
}
