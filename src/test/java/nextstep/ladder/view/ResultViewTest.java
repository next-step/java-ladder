package nextstep.ladder.view;

import nextstep.ladder.domain.Players;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ResultViewTest {

    @DisplayName("이름을 폭 5칸에 우측 정렬해 공백 한 칸으로 잇는다")
    @Test
    void toNameLine() {
        assertThat(ResultView.toNameLine(new Players("pobi,honux,crong,jk")))
                .isEqualTo(" pobi honux crong    jk");
    }
}
