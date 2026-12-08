package nextstep.ladder.domain;

import nextstep.ladder.dto.LadderShape;
import nextstep.ladder.dto.LineShape;
import nextstep.ladder.dto.PlayerResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LadderGameTest {

    @DisplayName("문자열 이름·실행 결과와 숫자 높이로 게임을 만들고 출력 자료에 이름 목록이 담긴다. (\"pobi,jk\", \"꽝,5000\", 2, 항상 true 전략 → names [\"pobi\", \"jk\"])")
    @Test
    public void test_1() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", 2, () -> true);

        LadderShape shape = ladderGame.shape();

        assertThat(shape.participants().names()).containsExactly("pobi", "jk");
    }

    @DisplayName("출력 자료에 사다리의 가로 라인 여부가 담긴다. (pobi,jk 와 꽝,5000, 높이 2, 항상 true 전략 → lines [[true], [true]])")
    @Test
    public void test_2() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", 2, () -> true);

        LadderShape shape = ladderGame.shape();

        assertThat(shape.lines()).containsExactly(new LineShape(List.of(true)), new LineShape(List.of(true)));
    }

    @DisplayName("사다리 폭은 참여자 수를 따른다. (pobi,honux,jk 와 꽝,5000,3000, 높이 1, 항상 false 전략 → lines [[false, false]])")
    @Test
    public void test_3() {
        LadderGame ladderGame = new LadderGame("pobi,honux,jk", "꽝,5000,3000", 1, () -> false);

        LadderShape shape = ladderGame.shape();

        assertThat(shape.lines()).containsExactly(new LineShape(List.of(false, false)));
    }

    @DisplayName("참여자 수와 사다리 폭이 다르면 예외 (pobi,honux,jk 와 꽝,5000,3000, 폭 2 사다리 → 실패)")
    @Test
    public void test_4() {
        Participants participants = new Participants("pobi,honux,jk", "꽝,5000,3000");
        Ladder ladder = new Ladder(List.of(new Line(true)));

        assertThatThrownBy(() -> new LadderGame(participants, ladder))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("출력 자료에 실행 결과 줄이 담긴다. (\"pobi,jk\", \"꽝,5000\" → prizes [\"꽝\", \"5000\"])")
    @Test
    public void test_5() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", 2, () -> true);

        LadderShape shape = ladderGame.shape();

        assertThat(shape.participants().prizes()).containsExactly("꽝", "5000");
    }

    @DisplayName("사다리를 타서 이름별 실행 결과를 만든다. (\"pobi,jk\", \"꽝,5000\", 1, 항상 true 전략 → pobi : 5000, jk : 꽝)")
    @Test
    public void test_6() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", 1, () -> true);

        LadderResult ladderResult = ladderGame.play();

        assertThat(ladderResult.toPlayerResults())
                .containsExactly(new PlayerResult("pobi", "5000"), new PlayerResult("jk", "꽝"));
    }

    @DisplayName("요구사항 예시 사다리를 타면 예시와 같은 결과가 나온다. (pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000)")
    @Test
    public void test_7() {
        Participants participants = new Participants("pobi,honux,crong,jk", "꽝,5000,꽝,3000");
        Ladder ladder = new Ladder(List.of(
                new Line(true, false, true),
                new Line(false, true, false),
                new Line(true, false, false),
                new Line(false, true, false),
                new Line(true, false, true)));
        LadderGame ladderGame = new LadderGame(participants, ladder);

        LadderResult ladderResult = ladderGame.play();

        assertThat(ladderResult.toPlayerResults()).containsExactly(
                new PlayerResult("pobi", "꽝"),
                new PlayerResult("honux", "3000"),
                new PlayerResult("crong", "꽝"),
                new PlayerResult("jk", "5000"));
    }
}
