package nextstep.ladder.line;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NamesTest {

    @DisplayName("이름 목록으로 참여자 목록을 만든다. (pobi,honux,crong,jk → 4명)")
    @Test
    public void test_1() {
        Names names = new Names(List.of("pobi", "honux", "crong", "jk"));

        assertThat(names.size()).isEqualTo(4);
    }

    @DisplayName("참여자가 2명보다 적으면 예외 (pobi → 실패 / pobi,jk → 성공) (직접 정한 부분)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Names(List.of("pobi")))
                .isInstanceOf(RuntimeException.class);
        assertThatCode(() -> new Names(List.of("pobi", "jk")))
                .doesNotThrowAnyException();
    }

    @DisplayName("같은 이름이 있으면 예외 (pobi,pobi → 실패 / \"pobi, pobi\" → 실패) (직접 정한 부분)")
    @ParameterizedTest
    @ValueSource(strings = {"pobi,pobi", "pobi, pobi"})
    public void test_3(String names) {
        assertThatThrownBy(() -> new Names(List.of(names.split(",", -1))))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("5글자를 넘는 이름이 있으면 예외 (pobi,abcdef → 실패) (Name이 검증)")
    @Test
    public void test_4() {
        assertThatThrownBy(() -> new Names(List.of("pobi", "abcdef")))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("참여자 이름들을 문자열 목록으로 바꾼다. (pobi,honux → [\"pobi\", \"honux\"])")
    @Test
    public void test_5() {
        Names names = new Names(List.of("pobi", "honux"));

        assertThat(names.toStrings()).containsExactly("pobi", "honux");
    }

    @DisplayName("쉼표 사이나 끝에 빈 이름이 있으면 예외 (pobi,,jk → 실패 / pobi,jk, → 실패) (직접 정한 부분)")
    @ParameterizedTest
    @ValueSource(strings = {"pobi,,jk", "pobi,jk,"})
    public void test_6(String names) {
        assertThatThrownBy(() -> new Names(List.of(names.split(",", -1))))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("위치의 이름을 알려 준다. (pobi,honux 에서 위치 1 → honux)")
    @Test
    public void test_7() {
        Names names = new Names(List.of("pobi", "honux"));

        assertThat(names.nameAt(1)).hasToString("honux");
    }

    @DisplayName("이름 중에 all이 있으면 예외 (pobi,all → 실패) (직접 정한 부분, Q21)")
    @Test
    public void test_8() {
        assertThatThrownBy(() -> new Names(List.of("pobi", "all")))
                .isInstanceOf(RuntimeException.class);
    }
}
