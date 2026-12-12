package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class NameTest {

    @DisplayName("이름이 5글자를 넘으면 예외가 발생한다")
    @Test
    void tooLongName() {
        assertThatThrownBy(() -> new Name("abcdef"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("이름이 비어 있으면 예외가 발생한다")
    @ParameterizedTest(name = "\"{0}\"")
    @ValueSource(strings = {"", " ", "   "})
    void blankName(String value) {
        assertThatThrownBy(() -> new Name(value))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("이름 앞뒤 공백은 무시한다")
    @Test
    void trimsName() {
        assertThat(new Name("  pobi  ").value()).isEqualTo("pobi");
    }

    @DisplayName("이름은 5글자까지 허용한다")
    @Test
    void maxLengthName() {
        assertThat(new Name("honux").value()).isEqualTo("honux");
    }
}
