package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NameTest {

    @DisplayName("1~5글자로 이름을 만들 수 있다. (a, pobi, honux → 성공)")
    @ParameterizedTest
    @ValueSource(strings = {"a", "pobi", "honux"})
    public void test_1(String name) {
        assertThatCode(() -> new Name(name))
                .doesNotThrowAnyException();
    }

    @DisplayName("5글자를 넘으면 예외 (abcdef → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Name("abcdef"))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("비어 있거나 공백뿐이거나 null이면 예외 (\"\", \"  \", null → 실패)")
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  "})
    public void test_3(String name) {
        assertThatThrownBy(() -> new Name(name))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("앞뒤 공백을 제거하고 검증한다. (\" honux \" → honux) (직접 정한 부분)")
    @Test
    public void test_4() {
        assertThatCode(() -> new Name(" honux "))
                .doesNotThrowAnyException();
    }

    @DisplayName("이름을 문자열로 바꿀 수 있다. (pobi → \"pobi\")")
    @ParameterizedTest
    @ValueSource(strings = {"pobi", " pobi "})
    public void test_5(String name) {
        assertThat(new Name(name)).hasToString("pobi");
    }

    @DisplayName("이름이 전체 조회 명령 all인지 알려 준다. (all, \" all \" → true / pobi → false) (Q21)")
    @Test
    public void test_6() {
        assertThat(new Name("all").isAll()).isTrue();
        assertThat(new Name(" all ").isAll()).isTrue();
        assertThat(new Name("pobi").isAll()).isFalse();
    }
}
