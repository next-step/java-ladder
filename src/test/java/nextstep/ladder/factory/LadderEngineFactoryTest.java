package nextstep.ladder.factory;

import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LadderEngineFactoryTest {

    @DisplayName("엔진을 돌려준다. (engine() 으로 \"pobi,honux\", \"꽝,5000\", 1 → 이름 [pobi, honux])")
    @Test
    public void test_1() {
        LadderEngine engine = new LadderEngineFactory().engine();

        LadderGame game = engine.create("pobi,honux", "꽝,5000", 1);

        assertThat(game.toNames()).containsExactly("pobi", "honux");
    }
}
