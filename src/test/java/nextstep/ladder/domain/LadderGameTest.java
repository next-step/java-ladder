package nextstep.ladder.domain;

import nextstep.ladder.engine.ArrivalLadder;
import nextstep.ladder.engine.Height;
import nextstep.ladder.engine.Line;
import nextstep.ladder.engine.LineLadder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class LadderGameTest {

    @DisplayName("문자열 이름·실행 결과와 LadderFactory로 게임을 만들고 이름 목록을 알려 준다. (\"pobi,jk\", \"꽝,5000\", width -> new LineLadder(width, new Height(2), () -> true) → [\"pobi\", \"jk\"])")
    @Test
    public void test_1() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", width -> new LineLadder(width, new Height(2), () -> true));

        assertThat(ladderGame.toNames()).containsExactly("pobi", "jk");
    }

    @DisplayName("사다리의 가로 라인 여부를 알려 준다. (pobi,jk 와 꽝,5000, 높이 2, 항상 true 전략 → [[true], [true]])")
    @Test
    public void test_2() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", width -> new LineLadder(width, new Height(2), () -> true));

        assertThat(ladderGame.toBridges()).containsExactly(List.of(true), List.of(true));
    }

    @DisplayName("사다리 폭은 참여자 수를 따른다. (pobi,honux,jk 와 꽝,5000,3000, 높이 1, 항상 false 전략 → [[false, false]])")
    @Test
    public void test_3() {
        LadderGame ladderGame = new LadderGame("pobi,honux,jk", "꽝,5000,3000", width -> new LineLadder(width, new Height(1), () -> false));

        assertThat(ladderGame.toBridges()).containsExactly(List.of(false, false));
    }

    @DisplayName("참여자 수와 사다리 폭이 다르면 예외 (pobi,honux,jk 와 꽝,5000,3000, 폭 2 사다리 → 실패)")
    @Test
    public void test_4() {
        Participants participants = new Participants("pobi,honux,jk", "꽝,5000,3000");
        LineLadder ladder = new LineLadder(List.of(new Line(true)));

        assertThatThrownBy(() -> new LadderGame(participants, ladder))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("실행 결과 목록을 알려 준다. (\"pobi,jk\", \"꽝,5000\" → [\"꽝\", \"5000\"])")
    @Test
    public void test_5() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", width -> new LineLadder(width, new Height(2), () -> true));

        assertThat(ladderGame.toPrizes()).containsExactly("꽝", "5000");
    }

    @DisplayName("사다리를 타서 이름별 실행 결과를 만든다. (\"pobi,jk\", \"꽝,5000\", 1, 항상 true 전략 → pobi : 5000, jk : 꽝)")
    @Test
    public void test_6() {
        LadderGame ladderGame = new LadderGame("pobi,jk", "꽝,5000", width -> new LineLadder(width, new Height(1), () -> true));

        LadderResult ladderResult = ladderGame.play();

        assertThat(ladderResult.toMap())
                .containsExactly(entry(new Name("pobi"), new Prize("5000")), entry(new Name("jk"), new Prize("꽝")));
    }

    @DisplayName("요구사항 예시 사다리를 타면 예시와 같은 결과가 나온다. (pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000)")
    @Test
    public void test_7() {
        Participants participants = new Participants("pobi,honux,crong,jk", "꽝,5000,꽝,3000");
        LineLadder ladder = new LineLadder(List.of(
                new Line(true, false, true),
                new Line(false, true, false),
                new Line(true, false, false),
                new Line(false, true, false),
                new Line(true, false, true)));
        LadderGame ladderGame = new LadderGame(participants, ladder);

        LadderResult ladderResult = ladderGame.play();

        assertThat(ladderResult.toMap()).containsExactly(
                entry(new Name("pobi"), new Prize("꽝")),
                entry(new Name("honux"), new Prize("3000")),
                entry(new Name("crong"), new Prize("꽝")),
                entry(new Name("jk"), new Prize("5000")));
    }

    @DisplayName("어느 구현으로 만들어도 같은 결과가 나온다. (요구사항 예시 사다리를 ArrivalLadder로 → pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000)")
    @Test
    public void test_8() {
        Participants participants = new Participants("pobi,honux,crong,jk", "꽝,5000,꽝,3000");
        ArrivalLadder ladder = new ArrivalLadder(List.of(
                new Line(true, false, true),
                new Line(false, true, false),
                new Line(true, false, false),
                new Line(false, true, false),
                new Line(true, false, true)));
        LadderGame ladderGame = new LadderGame(participants, ladder);

        LadderResult ladderResult = ladderGame.play();

        assertThat(ladderResult.toMap()).containsExactly(
                entry(new Name("pobi"), new Prize("꽝")),
                entry(new Name("honux"), new Prize("3000")),
                entry(new Name("crong"), new Prize("꽝")),
                entry(new Name("jk"), new Prize("5000")));
    }
}
