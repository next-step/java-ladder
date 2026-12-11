package nextstep.ladder.engine;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import nextstep.ladder.enginecore.CoreLadderEngine;
import nextstep.ladder.lineengine.LineLadder;
import nextstep.ladder.lineengine.Point;
import nextstep.ladder.lineengine.RandomLineGenerator;
import nextstep.ladder.rungengine.RandomRungRowGenerator;
import nextstep.ladder.rungengine.RungLadder;
import nextstep.ladder.rungengine.RungRow;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class LadderEngineTest {

    private static final List<String> NAMES = List.of("pobi", "honux", "crong", "jk");
    private static final List<String> PRIZES = List.of("꽝", "5000", "꽝", "3000");

    static Stream<LadderEngine> equivalentFixedEngines() {
        // 두 사다리의 generator는 타입이 다르지만, 같은 가로선 배치(|-----|     |-----|)를 내도록 맞춘다.
        return Stream.of(
                new CoreLadderEngine((height, participants) ->
                        new LineLadder(height, participants, () -> Point.CONNECTED)),
                new CoreLadderEngine((height, participants) ->
                        new RungLadder(height, participants.count(), width -> new RungRow(width, Set.of(0, 2)))));
    }

    static Stream<LadderEngine> randomEngines() {
        return Stream.of(
                new CoreLadderEngine((height, participants) ->
                        new LineLadder(height, participants, new RandomLineGenerator())),
                new CoreLadderEngine((height, participants) ->
                        new RungLadder(height, participants.count(), new RandomRungRowGenerator())));
    }

    @ParameterizedTest
    @MethodSource("equivalentFixedEngines")
    @DisplayName("어떤 사다리 구현체든 같은 입력과 같은 가로선 배치면 같은 결과를 낸다")
    void enginesProduceSameResult(LadderEngine engine) {
        LadderResult result = engine.run(NAMES, PRIZES, 1);

        assertThat(result.participantNames()).containsExactly("pobi", "honux", "crong", "jk");
        assertThat(result.prizeNames()).containsExactly("꽝", "5000", "꽝", "3000");
        assertThat(result.lines()).containsExactly(List.of(true, false, true));
        assertThat(result.allResults()).containsExactly(
                Map.entry("pobi", "5000"),
                Map.entry("honux", "꽝"),
                Map.entry("crong", "3000"),
                Map.entry("jk", "꽝"));
    }

    @ParameterizedTest
    @MethodSource("randomEngines")
    @DisplayName("생성 전략이 달라도 모든 엔진은 결과 계약의 불변식을 지킨다")
    void enginesKeepResultContract(LadderEngine engine) {
        LadderResult result = engine.run(NAMES, PRIZES, 5);

        assertThat(result.participantNames()).isEqualTo(NAMES);
        assertThat(result.prizeNames()).isEqualTo(PRIZES);
        assertThat(result.lines()).hasSize(5)
                .allSatisfy(line -> {
                    assertThat(line).hasSize(NAMES.size() - 1);
                    assertThat(hasOverlap(line)).isFalse();
                });
        assertThat(result.allResults().keySet()).containsExactlyElementsOf(NAMES);
        assertThat(result.allResults().values()).containsExactlyInAnyOrderElementsOf(PRIZES);
        NAMES.forEach(name ->
                assertThat(result.prizeOf(name)).isEqualTo(result.allResults().get(name)));
    }

    private boolean hasOverlap(List<Boolean> line) {
        return IntStream.range(1, line.size())
                .anyMatch(point -> line.get(point - 1) && line.get(point));
    }

    @ParameterizedTest
    @MethodSource("equivalentFixedEngines")
    @DisplayName("참여자 이름으로 당첨 결과를 조회할 수 있다")
    void prizeOf(LadderEngine engine) {
        LadderResult result = engine.run(NAMES, PRIZES, 1);

        assertThat(result.prizeOf("pobi")).isEqualTo("5000");
    }

    @ParameterizedTest
    @MethodSource("equivalentFixedEngines")
    @DisplayName("존재하지 않는 참여자를 조회하면 예외가 발생한다")
    void prizeOfUnknownName(LadderEngine engine) {
        LadderResult result = engine.run(NAMES, PRIZES, 1);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> result.prizeOf("unknown"));
    }

    @ParameterizedTest
    @MethodSource("equivalentFixedEngines")
    @DisplayName("실행 결과 개수가 참여자 수와 다르면 예외가 발생한다")
    void mismatchedPrizeCount(LadderEngine engine) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> engine.run(NAMES, List.of("꽝", "5000"), 1));
    }
}
