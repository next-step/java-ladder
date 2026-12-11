package nextstep.ladder.lineengine;

import static nextstep.ladder.lineengine.Point.CONNECTED;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Prizes;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LadderGameTest {

    @Test
    @DisplayName("참여자·사다리·실행 결과로 게임을 생성한다")
    void create() {
        Participants participants = new Participants("pobi,honux");
        Ladder ladder = new Ladder(new Height(2), participants, () -> CONNECTED);
        Prizes prizes = new Prizes("꽝,5000");

        assertThatCode(() -> new LadderGame(participants, ladder, prizes))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("실행 결과 개수가 참여자 수와 다르면 예외가 발생한다")
    void createWithMismatchedPrizeCount() {
        Participants participants = new Participants("pobi,honux");
        Ladder ladder = new Ladder(new Height(2), participants, () -> CONNECTED);
        Prizes prizes = new Prizes("꽝,5000,3000");

        assertThatIllegalArgumentException()
                .isThrownBy(() -> new LadderGame(participants, ladder, prizes));
    }

    @Test
    @DisplayName("무작위 사다리라도 play는 몇 번을 호출해도 같은 결과를 반환한다")
    void playIsRepeatable() {
        Participants participants = new Participants("pobi,honux,crong,jk");
        Ladder ladder = new Ladder(new Height(5), participants, new RandomLineGenerator());
        Prizes prizes = new Prizes("꽝,5000,꽝,3000");
        LadderGame ladderGame = new LadderGame(participants, ladder, prizes);

        assertThat(ladderGame.play().all()).isEqualTo(ladderGame.play().all());
    }
}