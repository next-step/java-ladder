package nextstep.ladder.line;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class LineLadderGameTest {

    @DisplayName("문자열 이름·실행 결과·높이·전략으로 게임을 만들고 이름 목록을 알려 준다. (\"pobi,jk\", \"꽝,5000\", 2, 항상 true 전략 → [\"pobi\", \"jk\"])")
    @Test
    public void test_1() {
        LineLadderGame ladderGame = new LineLadderGame(List.of("pobi", "jk"), List.of("꽝", "5000"), 2, () -> true);

        assertThat(ladderGame.toNames()).containsExactly("pobi", "jk");
    }

    @DisplayName("사다리의 가로 라인 여부를 알려 준다. (pobi,jk 와 꽝,5000, 높이 2, 항상 true 전략 → [[true], [true]])")
    @Test
    public void test_2() {
        LineLadderGame ladderGame = new LineLadderGame(List.of("pobi", "jk"), List.of("꽝", "5000"), 2, () -> true);

        assertThat(ladderGame.toBridges()).containsExactly(List.of(true), List.of(true));
    }

    @DisplayName("사다리 폭은 참여자 수를 따른다. (pobi,honux,jk 와 꽝,5000,3000, 높이 1, 항상 false 전략 → [[false, false]])")
    @Test
    public void test_3() {
        LineLadderGame ladderGame = new LineLadderGame(List.of("pobi", "honux", "jk"), List.of("꽝", "5000", "3000"), 1, () -> false);

        assertThat(ladderGame.toBridges()).containsExactly(List.of(false, false));
    }

    @DisplayName("참여자 수와 사다리 폭이 다르면 예외 (pobi,honux,jk 와 꽝,5000,3000, 폭 2 사다리 → 실패)")
    @Test
    public void test_4() {
        Participants participants = new Participants(List.of("pobi", "honux", "jk"), List.of("꽝", "5000", "3000"));
        LineLadder ladder = new LineLadder(List.of(new Line(true)));

        assertThatThrownBy(() -> new LineLadderGame(participants, ladder))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("실행 결과 목록을 알려 준다. (\"pobi,jk\", \"꽝,5000\" → [\"꽝\", \"5000\"])")
    @Test
    public void test_5() {
        LineLadderGame ladderGame = new LineLadderGame(List.of("pobi", "jk"), List.of("꽝", "5000"), 2, () -> true);

        assertThat(ladderGame.toPrizes()).containsExactly("꽝", "5000");
    }

    @DisplayName("사다리를 타서 이름별 실행 결과를 만든다. (\"pobi,jk\", \"꽝,5000\", 1, 항상 true 전략 → pobi : 5000, jk : 꽝)")
    @Test
    public void test_6() {
        LineLadderGame ladderGame = new LineLadderGame(List.of("pobi", "jk"), List.of("꽝", "5000"), 1, () -> true);

        LineLadderResult ladderResult = ladderGame.play();

        assertThat(ladderResult.toStrings())
                .containsExactly(entry("pobi", "5000"), entry("jk", "꽝"));
    }

    @DisplayName("요구사항 예시 사다리를 타면 예시와 같은 결과가 나온다. (pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000)")
    @Test
    public void test_7() {
        Participants participants = new Participants(List.of("pobi", "honux", "crong", "jk"), List.of("꽝", "5000", "꽝", "3000"));
        LineLadder ladder = new LineLadder(List.of(
                new Line(true, false, true),
                new Line(false, true, false),
                new Line(true, false, false),
                new Line(false, true, false),
                new Line(true, false, true)));
        LineLadderGame ladderGame = new LineLadderGame(participants, ladder);

        LineLadderResult ladderResult = ladderGame.play();

        assertThat(ladderResult.toStrings()).containsExactly(
                entry("pobi", "꽝"),
                entry("honux", "3000"),
                entry("crong", "꽝"),
                entry("jk", "5000"));
    }
}
