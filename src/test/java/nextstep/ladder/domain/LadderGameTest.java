package nextstep.ladder.domain;

import nextstep.ladder.dto.LadderResult;
import nextstep.ladder.dto.LineResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LadderGameTest {

    @DisplayName("출력 자료에 참여자 이름 목록이 담긴다. (pobi,jk, 높이 2, 항상 true 전략 → names [\"pobi\", \"jk\"])")
    @Test
    public void test_1() {
        LadderGame ladderGame = new LadderGame(new Names("pobi,jk"), new Height(2), () -> true);

        LadderResult result = ladderGame.result();

        assertThat(result.names()).containsExactly("pobi", "jk");
    }

    @DisplayName("출력 자료에 사다리의 가로 라인 여부가 담긴다. (pobi,jk, 높이 2, 항상 true 전략 → lines [[true], [true]])")
    @Test
    public void test_2() {
        LadderGame ladderGame = new LadderGame(new Names("pobi,jk"), new Height(2), () -> true);

        LadderResult result = ladderGame.result();

        assertThat(result.lines()).containsExactly(new LineResult(List.of(true)), new LineResult(List.of(true)));
    }

    @DisplayName("사다리 폭은 참여자 수를 따른다. (pobi,honux,jk, 높이 1, 항상 false 전략 → lines [[false, false]])")
    @Test
    public void test_3() {
        LadderGame ladderGame = new LadderGame(new Names("pobi,honux,jk"), new Height(1), () -> false);

        LadderResult result = ladderGame.result();

        assertThat(result.lines()).containsExactly(new LineResult(List.of(false, false)));
    }

    @DisplayName("이름 수와 사다리 폭이 다르면 예외 (pobi,honux,jk 와 폭 2 사다리 → 실패) (직접 정한 부분)")
    @Test
    public void test_4() {
        Names names = new Names("pobi,honux,jk");
        Ladder ladder = new Ladder(List.of(new Line(true)));

        assertThatThrownBy(() -> new LadderGame(names, ladder))
                .isInstanceOf(RuntimeException.class);
    }
}
