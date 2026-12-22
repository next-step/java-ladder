package nextstep.ladder.line;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PrizesTest {

    @DisplayName("실행 결과 목록을 만든다. 같은 값이 있어도 된다. (꽝,5000,꽝,3000 → 4개)")
    @Test
    public void test_1() {
        Prizes prizes = new Prizes(List.of("꽝", "5000", "꽝", "3000"));

        assertThat(prizes.size()).isEqualTo(4);
    }

    @DisplayName("쉼표 사이나 끝에 빈 값이 있으면 예외 (꽝,,5000 → 실패 / 꽝,5000, → 실패) (직접 정한 부분)")
    @ParameterizedTest
    @ValueSource(strings = {"꽝,,5000", "꽝,5000,"})
    public void test_2(String prizes) {
        assertThatThrownBy(() -> new Prizes(List.of(prizes.split(",", -1))))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("위치의 실행 결과를 알려 준다. (꽝,5000,꽝,3000 에서 위치 1 → 5000)")
    @Test
    public void test_3() {
        Prizes prizes = new Prizes(List.of("꽝", "5000", "꽝", "3000"));

        assertThat(prizes.prizeAt(1)).hasToString("5000");
    }

    @DisplayName("실행 결과들을 문자열 목록으로 바꾼다. (꽝,5000 → [\"꽝\", \"5000\"])")
    @Test
    public void test_4() {
        Prizes prizes = new Prizes(List.of("꽝", "5000"));

        assertThat(prizes.toStrings()).containsExactly("꽝", "5000");
    }
}
