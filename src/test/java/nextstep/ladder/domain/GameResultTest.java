package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.entry;

import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GameResultTest {

    @Test
    @DisplayName("Name과 Prize의 매핑으로 게임 결과를 생성한다")
    void create() {
        Map<Name, Prize> result = Map.of(new Name("pobi"), new Prize("꽝"));

        assertThatCode(() -> new GameResult(result))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("이름으로 개인별 결과를 조회한다")
    void prizeOf() {
        GameResult gameResult = new GameResult(Map.of(
                new Name("pobi"), new Prize("꽝"),
                new Name("honux"), new Prize("3000")));

        assertThat(gameResult.prizeOf(new Name("honux"))).isEqualTo(new Prize("3000"));
    }

    @Test
    @DisplayName("없는 이름으로 조회하면 예외가 발생한다")
    void prizeOfUnknownName() {
        GameResult gameResult = new GameResult(Map.of(new Name("pobi"), new Prize("꽝")));

        assertThatIllegalArgumentException()
                .isThrownBy(() -> gameResult.prizeOf(new Name("없는이")));
    }

    @Test
    @DisplayName("참여자·매칭 결과·실행 결과로 게임 결과를 생성한다")
    void createFromMatchingResult() {
        GameResult gameResult = new GameResult(
                new Participants("pobi,honux"),
                new MatchingResult(1, 0),
                new Prizes("꽝,5000"));

        assertThat(gameResult.all()).containsExactly(
                entry(new Name("pobi"), new Prize("5000")),
                entry(new Name("honux"), new Prize("꽝")));
    }

    @Test
    @DisplayName("실행 결과 개수가 참여자 수와 다르면 예외가 발생한다")
    void createWithMismatchedPrizeCount() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new GameResult(
                        new Participants("pobi,honux"),
                        new MatchingResult(1, 0),
                        new Prizes("꽝,5000,3000")));
    }

    @Test
    @DisplayName("전체 결과를 참여자 순서대로 제공한다")
    void all() {
        Map<Name, Prize> result = new LinkedHashMap<>();
        result.put(new Name("pobi"), new Prize("꽝"));
        result.put(new Name("honux"), new Prize("3000"));
        GameResult gameResult = new GameResult(result);

        assertThat(gameResult.all()).containsExactly(
                entry(new Name("pobi"), new Prize("꽝")),
                entry(new Name("honux"), new Prize("3000")));
    }
}