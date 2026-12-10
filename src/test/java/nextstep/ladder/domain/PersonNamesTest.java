package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PersonNamesTest {

    @Test
    @DisplayName("이름 목록으로 만들 수 있다")
    void 이름_목록으로_만들_수_있다() {
        List<PersonName> names = List.of(new PersonName("pobi"), new PersonName("honux"));

        assertThatCode(() -> new PersonNames(names)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("쉼표로 구분된 문자열로 만들 수 있다")
    void 쉼표로_구분된_문자열로_만들_수_있다() {
        assertThatCode(() -> new PersonNames("pobi,honux,crong,jk")).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("문자열 속 이름이 5글자를 넘으면 만들 수 없다")
    void 문자열_속_이름이_다섯글자를_넘으면_만들_수_없다() {
        assertThatThrownBy(() -> new PersonNames("pobi,crong1,jk"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("이름들을 순서대로 canvas에 그리고 줄을 끝낸다")
    void 이름들을_순서대로_그리고_줄을_끝낸다() {
        RecordingCanvas canvas = new RecordingCanvas();

        new PersonNames("pobi,honux,crong,jk").draw(canvas);

        assertThat(canvas.result()).isEqualTo("pobi,honux,crong,jk,endLine");
    }

    @Test
    @DisplayName("인원 수에 맞는 폭의 Line을 만든다")
    void 인원_수에_맞는_폭의_Line을_만든다() {
        RecordingCanvas canvas = new RecordingCanvas();
        PersonNames names = new PersonNames("pobi,honux,crong,jk");

        Line line = names.line(new FixedRungStrategy(Rung.DISCONNECTED));
        line.draw(canvas);

        assertThat(canvas.result())
                .isEqualTo("startLine,disconnected,disconnected,disconnected,endLine");
    }
}
