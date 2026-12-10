package nextstep.ladder.engine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LadderFactoryTest {

    @DisplayName("폭으로 사다리를 만든다. (width -> new LineLadder(width, new Height(2), () -> false), 폭 3 → 폭 3, 줄 2개)")
    @Test
    public void test_1() {
        LadderFactory ladderFactory = width -> new LineLadder(width, new Height(2), () -> false);

        Ladder ladder = ladderFactory.create(3);

        assertThat(ladder.width()).isEqualTo(3);
        assertThat(ladder.toBridges()).containsExactly(List.of(false, false), List.of(false, false));
    }
}
