package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LadderTest {

    @Test
    @DisplayName("높이만큼의 Line을 가진 사다리를 생성한다")
    void create() {
        Participants participants = Participants.from("pobi,honux,crong,jk");

        Ladder ladder = Ladder.of(new Height(3), participants, () -> true);

        Line expectedLine = new Line(true, false, true);
        assertThat(ladder).isEqualTo(new Ladder(expectedLine, expectedLine, expectedLine));
    }

    @Test
    @DisplayName("출력을 위해 Line 목록을 제공한다")
    void lines() {
        Line line = new Line(true, false);
        Ladder ladder = new Ladder(line, line);

        assertThat(ladder.lines()).containsExactly(line, line);
    }
}