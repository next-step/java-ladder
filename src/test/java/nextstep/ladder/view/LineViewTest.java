package nextstep.ladder.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class LineViewTest {

    @DisplayName("발판이 있는 칸은 -----, 없는 칸은 공백으로 한 줄을 그린다")
    @Test
    void toLine() {
        assertThat(LineView.toLine(new boolean[]{true, false, true}))
                .isEqualTo("|-----|     |-----|");
    }

    @DisplayName("발판이 하나도 없으면 빈 칸만 그린다")
    @Test
    void toLineWithoutRungs() {
        assertThat(LineView.toLine(new boolean[]{false, false, false}))
                .isEqualTo("|     |     |     |");
    }
}
