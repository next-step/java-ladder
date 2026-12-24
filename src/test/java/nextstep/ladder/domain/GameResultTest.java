package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class GameResultTest {

    private static final GameResult RESULT = new GameResult(pairs());

    @DisplayName("이름으로 자기 결과를 찾는다")
    @Test
    void find() {
        assertThat(RESULT.find(new Name("honux"))).isEqualTo(new Prize("5000"));
    }

    @DisplayName("없는 이름으로 찾으면 예외가 발생한다")
    @Test
    void unknownName() {
        assertThatThrownBy(() -> RESULT.find(new Name("none")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("받은 순서를 그대로 지킨다")
    @Test
    void keepsOrder() {
        assertThat(RESULT.all().keySet()).containsExactly(
                new Name("pobi"), new Name("honux"), new Name("crong"));
    }

    private static Map<Name, Prize> pairs() {
        Map<Name, Prize> pairs = new LinkedHashMap<>();
        pairs.put(new Name("pobi"), new Prize("꽝"));
        pairs.put(new Name("honux"), new Prize("5000"));
        pairs.put(new Name("crong"), new Prize("3000"));
        return pairs;
    }
}
