package nextstep.ladder.line;

import nextstep.ladder.engine.LadderGame;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LineLadderEngineTest {

    @DisplayName("이름·실행 결과·높이로 게임을 만든다. (\"pobi,honux\", \"꽝,5000\", 2, 항상 true 전략 → 이름 [pobi, honux], 줄 [[true], [true]])")
    @Test
    public void test_1() {
        LineLadderEngine engine = new LineLadderEngine(() -> true);

        LadderGame game = engine.create(List.of("pobi", "honux"), List.of("꽝", "5000"), 2);

        assertThat(game.toNames()).containsExactly("pobi", "honux");
        assertThat(game.toBridges()).containsExactly(List.of(true), List.of(true));
    }
}
