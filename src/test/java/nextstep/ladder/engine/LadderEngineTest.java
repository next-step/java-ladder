package nextstep.ladder.engine;

import nextstep.ladder.grid.GridLadderEngine;
import nextstep.ladder.line.LineLadderEngine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class LadderEngineTest {

    private static final List<String> EXAMPLE_NAMES = List.of("pobi", "honux", "crong", "jk");
    private static final List<String> EXAMPLE_PRIZES = List.of("꽝", "5000", "꽝", "3000");
    private static final int EXAMPLE_HEIGHT = 5;

    static Stream<Named<Function<BridgeStrategy, LadderEngine>>> engines() {
        return Stream.of(
                Named.of("line", LineLadderEngine::new),
                Named.of("grid", GridLadderEngine::new));
    }

    @DisplayName("이름과 실행 결과를 입력 순서대로 알려 준다. (\"pobi,honux,crong,jk\", \"꽝,5000,꽝,3000\" → [pobi, honux, crong, jk], [꽝, 5000, 꽝, 3000])")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_1(Function<BridgeStrategy, LadderEngine> engine) {
        LadderGame game = engine.apply(() -> false).create(EXAMPLE_NAMES, EXAMPLE_PRIZES, EXAMPLE_HEIGHT);

        assertThat(game.toNames()).containsExactly("pobi", "honux", "crong", "jk");
        assertThat(game.toPrizes()).containsExactly("꽝", "5000", "꽝", "3000");
    }

    @DisplayName("높이만큼 줄을, 줄마다 (참여자 수 - 1)칸을 만들고 이웃한 칸에 연달아 가로 라인을 놓지 않는다. (4명, 높이 5, 항상 true 전략 → 5줄 모두 [true, false, true])")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_2(Function<BridgeStrategy, LadderEngine> engine) {
        LadderGame game = engine.apply(() -> true).create(EXAMPLE_NAMES, EXAMPLE_PRIZES, EXAMPLE_HEIGHT);

        assertThat(game.toBridges())
                .hasSize(EXAMPLE_HEIGHT)
                .allSatisfy(bridges -> assertThat(bridges).containsExactly(true, false, true));
    }

    @DisplayName("같은 순서로 답하는 전략이면 요구사항 예시 사다리를 만든다. (Q56)")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_3(Function<BridgeStrategy, LadderEngine> engine) {
        LadderGame game = exampleGame(engine);

        assertThat(game.toBridges()).containsExactly(
                List.of(true, false, true),
                List.of(false, true, false),
                List.of(true, false, false),
                List.of(false, true, false),
                List.of(true, false, true));
    }

    @DisplayName("요구사항 예시 사다리에서 이름으로 실행 결과를 알려 준다. (pobi → 꽝 / honux → 3000 / crong → 꽝 / jk → 5000)")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_4(Function<BridgeStrategy, LadderEngine> engine) {
        LadderResult result = exampleGame(engine).play();

        assertThat(result.prizeOf("pobi")).isEqualTo("꽝");
        assertThat(result.prizeOf("honux")).isEqualTo("3000");
        assertThat(result.prizeOf("crong")).isEqualTo("꽝");
        assertThat(result.prizeOf("jk")).isEqualTo("5000");
    }

    @DisplayName("전체 결과를 참여자 순서대로 알려 준다. (pobi=꽝, honux=3000, crong=꽝, jk=5000)")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_5(Function<BridgeStrategy, LadderEngine> engine) {
        LadderResult result = exampleGame(engine).play();

        assertThat(result.toStrings()).containsExactly(
                entry("pobi", "꽝"),
                entry("honux", "3000"),
                entry("crong", "꽝"),
                entry("jk", "5000"));
    }

    @DisplayName("이름이 잘못되면 예외 (\"pobi,\", \"pobi,abcdef\", \"pobi,pobi\", \"pobi,all\", \"pobi\" → 실패) (Q57)")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_6(Function<BridgeStrategy, LadderEngine> engine) {
        LadderEngine ladderEngine = engine.apply(() -> false);

        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi", ""), List.of("꽝", "5000"), 1)).isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi", "abcdef"), List.of("꽝", "5000"), 1)).isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi", "pobi"), List.of("꽝", "5000"), 1)).isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi", "all"), List.of("꽝", "5000"), 1)).isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi"), List.of("꽝"), 1)).isInstanceOf(RuntimeException.class);
    }

    @DisplayName("실행 결과 수가 다르거나 결과가 잘못되거나 높이가 1 미만이면 예외 (\"꽝\" 하나, \"꽝,\", 높이 0 → 실패) (Q57)")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_7(Function<BridgeStrategy, LadderEngine> engine) {
        LadderEngine ladderEngine = engine.apply(() -> false);

        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi", "honux"), List.of("꽝"), 1)).isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi", "honux"), List.of("꽝", ""), 1)).isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> ladderEngine.create(List.of("pobi", "honux"), List.of("꽝", "5000"), 0)).isInstanceOf(RuntimeException.class);
    }

    @DisplayName("참여자가 아닌 이름으로 조회하면 예외 (\"없는이\" → 실패)")
    @ParameterizedTest(name = "{0}")
    @MethodSource("engines")
    public void test_8(Function<BridgeStrategy, LadderEngine> engine) {
        LadderResult result = exampleGame(engine).play();

        assertThatThrownBy(() -> result.prizeOf("없는이")).isInstanceOf(RuntimeException.class);
    }

    private LadderGame exampleGame(Function<BridgeStrategy, LadderEngine> engine) {
        BridgeStrategy exampleStrategy = answersInOrder(
                true, true,
                false, true,
                true, false,
                false, true,
                true, true);
        return engine.apply(exampleStrategy).create(EXAMPLE_NAMES, EXAMPLE_PRIZES, EXAMPLE_HEIGHT);
    }

    private BridgeStrategy answersInOrder(Boolean... answers) {
        Iterator<Boolean> iterator = List.of(answers).iterator();
        return iterator::next;
    }
}
