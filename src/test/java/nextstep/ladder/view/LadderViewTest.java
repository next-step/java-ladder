package nextstep.ladder.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class LadderViewTest {

    @DisplayName("값을 폭 5칸에 우측 정렬해 공백 한 칸으로 잇는다")
    @Test
    void toColumnLine() {
        assertThat(LadderView.toColumnLine(List.of("pobi", "honux", "crong", "jk")))
                .isEqualTo(" pobi honux crong    jk");
    }

    @DisplayName("상품 줄도 같은 규칙으로 잇는다")
    @Test
    void toPrizeLine() {
        assertThat(LadderView.toColumnLine(List.of("꽝", "5000", "꽝", "3000")))
                .isEqualTo("    꽝  5000     꽝  3000");
    }
}
