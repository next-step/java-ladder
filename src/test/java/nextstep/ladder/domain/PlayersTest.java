package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PlayersTest {

    @DisplayName("쉼표로 구분된 문자열로 참여자를 입력 순서대로 만든다")
    @Test
    void createsPlayers() {
        Players players = new Players("pobi,honux,crong,jk");

        assertThat(players.names()).containsExactly(
                new Name("pobi"), new Name("honux"), new Name("crong"), new Name("jk"));
    }

    @DisplayName("참여자가 둘보다 적으면 사다리를 탈 수 없다")
    @Test
    void tooFewPlayers() {
        assertThatThrownBy(() -> new Players("pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("참여자 수를 센다")
    @Test
    void count() {
        Players players = new Players("pobi,honux,crong,jk");

        assertThat(players.count()).isEqualTo(4);
    }
    @DisplayName("같은 이름이 둘 이상이면 예외가 발생한다")
    @Test
    void duplicatedNames() {
        assertThatThrownBy(() -> new Players("pobi,honux,pobi"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
