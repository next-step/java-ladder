package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RandomRungStrategyTest {

    @Test
    @DisplayName("무작위 strategy는 연결 또는 비연결 Rung을 돌려준다")
    void 무작위_strategy는_연결_또는_비연결_Rung을_돌려준다() {
        RungStrategy strategy = new RandomRungStrategy();

        assertThat(strategy.rung()).isIn(Rung.CONNECTED, Rung.DISCONNECTED);
    }
}
