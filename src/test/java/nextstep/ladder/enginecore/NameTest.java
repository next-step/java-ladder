package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class NameTest {

    @Test
    @DisplayName("이름을 생성하면 앞뒤 공백이 제거된다")
    void create() {
        Name name = new Name(" pobi ");

        assertThat(name.value()).isEqualTo("pobi");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    @DisplayName("이름이 null이거나 빈 값, 공백이면 예외가 발생한다")
    void createWithBlank(String value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Name(value));
    }

    @Test
    @DisplayName("이름이 5글자를 초과하면 예외가 발생한다")
    void createWithTooLongValue() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Name("여섯글자이름"));
    }

    @Test
    @DisplayName("5글자 이름은 생성할 수 있다")
    void createWithMaximumLengthValue() {
        Name name = new Name("honux");

        assertThat(name.value()).isEqualTo("honux");
    }

    @Test
    @DisplayName("이름의 길이를 제공한다")
    void length() {
        Name name = new Name("jk");

        assertThat(name.length()).isEqualTo(2);
    }
}