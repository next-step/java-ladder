package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PrizesTest {

    @DisplayName("쉼표로 구분된 문자열로 실행 결과를 만든다")
    @Test
    void create() {
        Prizes prizes = new Prizes("꽝,5000,꽝,3000");

        assertThat(prizes.count()).isEqualTo(4);
        assertThat(prizes.prizeAt(1)).isEqualTo(new Prize("5000"));
    }
}
