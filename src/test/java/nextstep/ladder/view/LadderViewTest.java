package nextstep.ladder.view;

import nextstep.ladder.domain.Players;
import nextstep.ladder.domain.Prizes;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LadderViewTest {

    @DisplayName("이름을 폭 5칸에 우측 정렬해 공백 한 칸으로 잇는다")
    @Test
    void toNameLine() {
        assertThat(LadderView.toNameLine(new Players("pobi,honux,crong,jk")))
                .isEqualTo(" pobi honux crong    jk");
    }
    @DisplayName("상품 줄을 폭 5칸에 우측 정렬해 공백 한 칸으로 잇는다")
    @Test
    void toPrizeLine() {
        assertThat(LadderView.toPrizeLine(new Prizes("꽝,5000,꽝,3000")))
                .isEqualTo("    꽝  5000     꽝  3000");
    }
}
