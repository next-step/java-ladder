package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThatCode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class HeightTest {

    @Test
    @DisplayName("1 이상의 값으로 만들 수 있다")
    void 일_이상의_값으로_만들_수_있다() {
        assertThatCode(() -> new Height(1)).doesNotThrowAnyException();
        assertThatCode(() -> new Height(5)).doesNotThrowAnyException();
    }
}
