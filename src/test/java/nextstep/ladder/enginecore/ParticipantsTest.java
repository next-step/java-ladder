package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ParticipantsTest {

    @Test
    @DisplayName("Name 목록으로 참여자들을 생성한다")
    void create() {
        List<Name> names = List.of(new Name("pobi"), new Name("honux"));

        assertThatCode(() -> new Participants(names))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("쉼표로 구분된 문자열로 참여자들을 생성한다")
    void createFromCommaSeparatedValue() {
        Participants participants = new Participants("pobi, honux ,crong,jk");

        assertThat(participants).isEqualTo(new Participants(
                new Name("pobi"), new Name("honux"), new Name("crong"), new Name("jk")));
    }

    @Test
    @DisplayName("최소 인원 2명으로 생성할 수 있다")
    void createWithMinimumCount() {
        assertThatCode(() -> new Participants(new Name("pobi"), new Name("honux")))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("참여자가 2명 미만이면 예외가 발생한다")
    void createWithSingleParticipant() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Participants("pobi"));
    }

    @Test
    @DisplayName("참여자 수를 제공한다")
    void count() {
        Participants participants = new Participants("pobi,honux,crong,jk");

        assertThat(participants.count()).isEqualTo(4);
    }

    @Test
    @DisplayName("위치의 참여자 이름을 제공한다")
    void nameAt() {
        Participants participants = new Participants("pobi,honux,crong,jk");

        assertThat(participants.nameAt(new Position(2))).isEqualTo(new Name("crong"));
    }
}