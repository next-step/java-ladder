package nextstep.ladder.domain;

import nextstep.ladder.dto.ParticipantsShape;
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
        assertThatCode(() -> new Participants("pobi,honux", "꽝,5000"))
                .doesNotThrowAnyException();
    }

    @DisplayName("이름 수와 실행 결과 수가 다르면 예외 (pobi,honux 와 꽝 → 실패 / pobi,honux 와 꽝,5000,3000 → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Participants("pobi,honux", "꽝"))
                .isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> new Participants("pobi,honux", "꽝,5000,3000"))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("참여자 수를 알려 준다. (pobi,honux 와 꽝,5000 → 2)")
    @Test
    public void test_3() {
        Participants participants = new Participants("pobi,honux", "꽝,5000");

        assertThat(participants.size()).isEqualTo(2);
    }

    @DisplayName("위치의 이름과 실행 결과를 알려 준다. (pobi,honux 와 꽝,5000 에서 위치 1 → honux, 5000)")
    @Test
    public void test_4() {
        Participants participants = new Participants("pobi,honux", "꽝,5000");

        assertThat(participants.nameAt(1)).hasToString("honux");
        assertThat(participants.prizeAt(1)).hasToString("5000");
    }

    @DisplayName("이름들과 실행 결과들을 출력 자료로 바꾼다. (pobi,honux 와 꽝,5000 → ParticipantsShape([\"pobi\", \"honux\"], [\"꽝\", \"5000\"])) (규칙 7, Q28)")
    @Test
    public void test_5() {
        Participants participants = new Participants("pobi,honux", "꽝,5000");

        assertThat(participants.toShape())
                .isEqualTo(new ParticipantsShape(List.of("pobi", "honux"), List.of("꽝", "5000")));
    }
}
