package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PlayersTest {

    @DisplayName("쉼표로 구분된 문자열로 참여자를 입력 순서대로 만든다")
    @Test
    void createsPlayers() {
        Players players = new Players("pobi,honux,crong,jk");

        assertThat(players.names()).containsExactly("pobi", "honux", "crong", "jk");
    }

    @DisplayName("쉼표가 없으면 참여자가 한 명이다")
    @Test
    void createsSinglePlayer() {
        Players players = new Players("pobi");

        assertThat(players.names()).containsExactly("pobi");
    }

    @DisplayName("참여자 수를 센다")
    @Test
    void count() {
        Players players = new Players("pobi,honux,crong,jk");

        assertThat(players.count()).isEqualTo(4);
    }
}
