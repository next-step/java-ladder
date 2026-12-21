package nextstep.ladder.view;

import nextstep.ladder.domain.Line;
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

    @DisplayName("오른쪽으로 가는 칸은 -----, 아닌 칸은 공백으로 한 줄을 그린다")
    @Test
    void toLine() {
        Line line = new Line(4, () -> true);

        assertThat(LadderView.toLine(line)).isEqualTo("|-----|     |-----|");
    }

    @DisplayName("발판이 하나도 없으면 빈 칸만 그린다")
    @Test
    void toLineWithoutRungs() {
        Line line = new Line(4, () -> false);

        assertThat(LadderView.toLine(line)).isEqualTo("|     |     |     |");
    }
    @DisplayName("상품 줄을 폭 5칸에 우측 정렬해 공백 한 칸으로 잇는다")
    @Test
    void toPrizeLine() {
        assertThat(LadderView.toPrizeLine(new Prizes("꽝,5000,꽝,3000")))
                .isEqualTo("    꽝  5000     꽝  3000");
    }
}
