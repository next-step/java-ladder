package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class GameResultTest {

    private static final Players PLAYERS = new Players("pobi,honux,crong,jk");
    private static final Ladder NO_RUNGS = new Ladder(PLAYERS, new Height(1), () -> false);

    @DisplayName("발판이 없으면 자기 자리의 상품을 받는다")
    @Test
    void matchesByPosition() {
        GameResult result = GameResult.of(PLAYERS, NO_RUNGS, new Prizes("꽝,5000,꽝,3000"));

        assertThat(result.find(new Name("pobi"))).isEqualTo(new Prize("꽝"));
        assertThat(result.find(new Name("honux"))).isEqualTo(new Prize("5000"));
        assertThat(result.find(new Name("jk"))).isEqualTo(new Prize("3000"));
    }

    @DisplayName("사다리를 타고 도착한 자리의 상품을 받는다")
    @Test
    void matchesByArrival() {
        Ladder ladder = new Ladder(PLAYERS, new Height(1), () -> true);

        GameResult result = GameResult.of(PLAYERS, ladder, new Prizes("꽝,5000,꽝,3000"));

        assertThat(result.find(new Name("pobi"))).isEqualTo(new Prize("5000"));
        assertThat(result.find(new Name("honux"))).isEqualTo(new Prize("꽝"));
        assertThat(result.find(new Name("crong"))).isEqualTo(new Prize("3000"));
        assertThat(result.find(new Name("jk"))).isEqualTo(new Prize("꽝"));
    }

    @DisplayName("전체 결과는 참여자 입력 순서를 지킨다")
    @Test
    void keepsInputOrder() {
        GameResult result = GameResult.of(PLAYERS, NO_RUNGS, new Prizes("꽝,5000,꽝,3000"));

        assertThat(result.all().keySet()).containsExactly(
                new Name("pobi"), new Name("honux"), new Name("crong"), new Name("jk"));
    }

    @DisplayName("참여자 수와 실행 결과 수가 다르면 예외가 발생한다")
    @Test
    void countMismatch() {
        assertThatThrownBy(() -> GameResult.of(PLAYERS, NO_RUNGS, new Prizes("꽝,5000,꽝")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("없는 이름으로 찾으면 예외가 발생한다")
    @Test
    void unknownName() {
        GameResult result = GameResult.of(PLAYERS, NO_RUNGS, new Prizes("꽝,5000,꽝,3000"));

        assertThatThrownBy(() -> result.find(new Name("none")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
