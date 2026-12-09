package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class HeightTest {

    @Test
    @DisplayName("1 이상의 값으로 만들 수 있다")
    void 일_이상의_값으로_만들_수_있다() {
        assertThatCode(() -> new Height(1)).doesNotThrowAnyException();
        assertThatCode(() -> new Height(5)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("1 미만의 값은 만들 수 없다")
    void 일_미만의_값은_만들_수_없다() {
        assertThatThrownBy(() -> new Height(0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Height(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("숫자 문자열로 만들 수 있다")
    void 숫자_문자열로_만들_수_있다() {
        assertThatCode(() -> new Height("5")).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("숫자가 아닌 문자열은 만들 수 없다")
    void 숫자가_아닌_문자열은_만들_수_없다() {
        assertThatThrownBy(() -> new Height("abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("높이만큼 반복해 값을 만든다")
    void 높이만큼_반복해_값을_만든다() {
        List<String> copies = new Height(3).copies(() -> "x");

        assertThat(copies).containsExactly("x", "x", "x");
    }
}
