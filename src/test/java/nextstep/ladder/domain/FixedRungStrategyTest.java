package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FixedRungStrategyTest {

    @Test
    @DisplayName("고정 strategy는 정해진 Rung을 돌려준다")
    void 고정_strategy는_정해진_Rung을_돌려준다() {
        RungStrategy strategy = new FixedRungStrategy(Rung.CONNECTED);

        assertThat(strategy.rung()).isSameAs(Rung.CONNECTED);
    }
}
