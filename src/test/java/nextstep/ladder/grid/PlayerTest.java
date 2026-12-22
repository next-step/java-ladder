package nextstep.ladder.grid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PlayerTest {

    @DisplayName("이름이 비었거나 5글자를 넘거나 all이면 예외 (\"\" / \"abcdef\" / \"all\" → 실패) (직접 정한 부분, Q21)")
    @ParameterizedTest
    @ValueSource(strings = {"", " ", "abcdef", "all"})
    public void test_1(String name) {
        assertThatThrownBy(() -> new Player(name))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("이름을 문자열로 알려 준다. (\"pobi\" → \"pobi\")")
    @Test
    public void test_2() {
        assertThat(new Player("pobi")).hasToString("pobi");
    }

    @DisplayName("같은 이름의 Player는 같다. (\"pobi\" == \"pobi\")")
    @Test
    public void test_3() {
        assertThat(new Player("pobi")).isEqualTo(new Player("pobi"));
    }
}
