package nextstep.ladder.engine;

import nextstep.ladder.engine.chain.ChainLadderGame;
import nextstep.ladder.engine.rungset.RungSetLadderGame;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.*;

/**
 * 두 엔진 구현체가 같은 계약을 지키는지 한 곳에서 검증한다.
 * 난수를 소비하는 순서는 구현마다 다를 수 있으므로, 사다리의 모양이 아니라 성질을 검증한다.
 */
class LadderGameContractTest {

    private static final String NAMES = "pobi,honux,crong,jk";
    private static final String PRIZES = "꽝,5000,꽝,3000";

    interface Engine {
        LadderGame create(String names, String prizes, int height, BooleanSupplier generator);
    }

    static Stream<org.junit.jupiter.params.provider.Arguments> engines() {
        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of("chain", (Engine) ChainLadderGame::new),
                org.junit.jupiter.params.provider.Arguments.of("rungset", (Engine) RungSetLadderGame::new));
    }

    @DisplayName("발판이 없으면 모두 자기 자리의 상품을 받는다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    void withoutRungs(String name, Engine engine) {
        LadderGame game = engine.create(NAMES, PRIZES, 5, () -> false);

        assertThat(game.play()).containsExactly(
                Map.entry("pobi", "꽝"),
                Map.entry("honux", "5000"),
                Map.entry("crong", "꽝"),
                Map.entry("jk", "3000"));
    }

    @DisplayName("모든 상품이 정확히 한 번씩 배정된다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    void everyPrizeOnce(String name, Engine engine) {
        LadderGame game = engine.create(NAMES, PRIZES, 10, new Random()::nextBoolean);

        Map<String, String> result = game.play();

        assertThat(result.keySet()).containsExactlyElementsOf(game.names());
        assertThat(result.values()).containsExactlyInAnyOrderElementsOf(game.prizes());
    }

    @DisplayName("격자는 높이만큼의 줄과 참여자 수 - 1 개의 칸을 가진다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    void gridSize(String name, Engine engine) {
        LadderGame game = engine.create(NAMES, PRIZES, 7, new Random()::nextBoolean);

        assertThat(game.rungs()).hasDimensions(7, 3);
    }

    @DisplayName("발판은 서로 붙어 있지 않다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    void rungsDoNotTouch(String name, Engine engine) {
        LadderGame game = engine.create(NAMES, PRIZES, 100, new Random()::nextBoolean);

        for (boolean[] row : game.rungs()) {
            assertThat(hasTouchingRungs(row)).isFalse();
        }
    }

    @DisplayName("이름과 상품은 입력 순서를 지킨다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    void keepsInputOrder(String name, Engine engine) {
        LadderGame game = engine.create(NAMES, PRIZES, 5, () -> true);

        assertThat(game.names()).isEqualTo(List.of("pobi", "honux", "crong", "jk"));
        assertThat(game.prizes()).isEqualTo(List.of("꽝", "5000", "꽝", "3000"));
    }

    @DisplayName("참여자 수와 실행 결과 수가 다르면 예외가 발생한다")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    void countMismatch(String name, Engine engine) {
        LadderGame game = engine.create(NAMES, "꽝,5000,꽝", 5, () -> true);

        assertThatThrownBy(game::play).isInstanceOf(IllegalArgumentException.class);
    }

    private static boolean hasTouchingRungs(boolean[] row) {
        for (int column = 0; column < row.length - 1; column++) {
            if (row[column] && row[column + 1]) {
                return true;
            }
        }
        return false;
    }
}
