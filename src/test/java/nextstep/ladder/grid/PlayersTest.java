package nextstep.ladder.grid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PlayersTest {

    @DisplayName("이름을 입력 순서대로 갖는다. ([pobi, honux] → [pobi, honux])")
    @Test
    public void test_1() {
        Players players = new Players(List.of("pobi", "honux"));

        assertThat(players.toStrings()).containsExactly("pobi", "honux");
    }

    @DisplayName("이름이 비었거나 5글자를 넘으면 예외 (\"pobi,\", \"pobi,,jk\", \"pobi,abcdef\" → 실패)")
    @ParameterizedTest
    @ValueSource(strings = {"pobi,", "pobi,,jk", "pobi,abcdef"})
    public void test_2(String names) {
        assertThatThrownBy(() -> new Players(List.of(names.split(",", -1))))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("2명 미만이거나 같은 이름이 있거나 all이 있으면 예외 (\"pobi\", \"pobi,pobi\", \"pobi,all\" → 실패) (직접 정한 부분, Q2, Q3, Q21)")
    @ParameterizedTest
    @ValueSource(strings = {"pobi", "pobi,pobi", "pobi,all"})
    public void test_3(String names) {
        assertThatThrownBy(() -> new Players(List.of(names.split(",", -1))))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("이름의 순서를 알려 준다. (pobi,honux 에서 \"honux\" → 1 / \"없는이\" → 예외)")
    @Test
    public void test_4() {
        Players players = new Players(List.of("pobi", "honux"));

        assertThat(players.indexOf("honux")).isEqualTo(1);
        assertThatThrownBy(() -> players.indexOf("없는이"))
                .isInstanceOf(RuntimeException.class);
    }
}
