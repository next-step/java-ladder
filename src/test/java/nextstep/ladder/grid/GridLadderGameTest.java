package nextstep.ladder.grid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class GridLadderGameTest {

    @DisplayName("참여자 수와 격자 폭이 다르면 예외 (2명 + 폭 4 격자 → 실패)")
    @Test
    public void test_1() {
        Entries entries = new Entries(List.of("pobi", "honux"), List.of("꽝", "5000"));
        GridLadder ladder = new GridLadder(new boolean[][]{{false, false, false}});

        assertThatThrownBy(() -> new GridLadderGame(entries, ladder))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("이름·실행 결과·가로 라인 여부를 기본 값으로 알려 주고 사다리를 탄다. (\"pobi,honux\", \"꽝,5000\", 1, 항상 true 전략 → [pobi, honux], [꽝, 5000], [[true]], pobi=5000, honux=꽝)")
    @Test
    public void test_2() {
        GridLadderGame game = new GridLadderGame(List.of("pobi", "honux"), List.of("꽝", "5000"), 1, () -> true);

        assertThat(game.toNames()).containsExactly("pobi", "honux");
        assertThat(game.toPrizes()).containsExactly("꽝", "5000");
        assertThat(game.toBridges()).containsExactly(List.of(true));
        assertThat(game.play().toStrings()).containsExactly(entry("pobi", "5000"), entry("honux", "꽝"));
    }
}
