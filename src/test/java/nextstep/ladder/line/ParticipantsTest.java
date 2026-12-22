package nextstep.ladder.line;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ParticipantsTest {

    @DisplayName("이름과 실행 결과로 참여자를 만든다. (pobi,honux 와 꽝,5000 → 성공)")
    @Test
    public void test_1() {
        assertThatCode(() -> new Participants(List.of("pobi", "honux"), List.of("꽝", "5000")))
                .doesNotThrowAnyException();
    }

    @DisplayName("이름 수와 실행 결과 수가 다르면 예외 (pobi,honux 와 꽝 → 실패 / pobi,honux 와 꽝,5000,3000 → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Participants(List.of("pobi", "honux"), List.of("꽝")))
                .isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> new Participants(List.of("pobi", "honux"), List.of("꽝", "5000", "3000")))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("참여자 수를 알려 준다. (pobi,honux 와 꽝,5000 → 2)")
    @Test
    public void test_3() {
        Participants participants = new Participants(List.of("pobi", "honux"), List.of("꽝", "5000"));

        assertThat(participants.size()).isEqualTo(2);
    }

    @DisplayName("이름들과 실행 결과들을 문자열 목록으로 바꾼다. (pobi,honux 와 꽝,5000 → [\"pobi\", \"honux\"], [\"꽝\", \"5000\"]) (PR #2446)")
    @Test
    public void test_5() {
        Participants participants = new Participants(List.of("pobi", "honux"), List.of("꽝", "5000"));

        assertThat(participants.toNames()).containsExactly("pobi", "honux");
        assertThat(participants.toPrizes()).containsExactly("꽝", "5000");
    }

    @DisplayName("참여자가 사다리를 받아 이름별 실행 결과를 만든다. (pobi,honux,crong,jk 와 꽝,5000,꽝,3000, 요구사항 예시 사다리 → pobi : 꽝, honux : 3000, crong : 꽝, jk : 5000)")
    @Test
    public void test_6() {
        Participants participants = new Participants(List.of("pobi", "honux", "crong", "jk"), List.of("꽝", "5000", "꽝", "3000"));
        LineLadder ladder = new LineLadder(List.of(
                new Line(true, false, true),
                new Line(false, true, false),
                new Line(true, false, false),
                new Line(false, true, false),
                new Line(true, false, true)));

        LineLadderResult ladderResult = participants.match(ladder);

        assertThat(ladderResult.prizeOf("pobi")).isEqualTo("꽝");
        assertThat(ladderResult.prizeOf("honux")).isEqualTo("3000");
        assertThat(ladderResult.prizeOf("crong")).isEqualTo("꽝");
        assertThat(ladderResult.prizeOf("jk")).isEqualTo("5000");
    }
}
