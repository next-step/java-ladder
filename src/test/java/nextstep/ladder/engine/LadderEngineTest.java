package nextstep.ladder.engine;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import nextstep.ladder.lineengine.LineLadderEngine;
import nextstep.ladder.rungengine.RungLadderEngine;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class LadderEngineTest {

    private static final List<String> NAMES = List.of("pobi", "honux", "crong", "jk");
    private static final List<String> PRIZES = List.of("꽝", "5000", "꽝", "3000");

    static Stream<LadderEngine> alwaysConnectedEngines() {
        return Stream.of(new LineLadderEngine(() -> true), new RungLadderEngine(() -> true));
    }

    @ParameterizedTest
    @MethodSource("alwaysConnectedEngines")
    @DisplayName("어떤 엔진 구현체든 같은 입력과 같은 가로선 배치면 같은 결과를 낸다")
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
    @MethodSource("alwaysConnectedEngines")
    @DisplayName("참여자 이름으로 당첨 결과를 조회할 수 있다")
    void prizeOf(LadderEngine engine) {
        LadderResult result = engine.run(NAMES, PRIZES, 1);

        assertThat(result.prizeOf("pobi")).isEqualTo("5000");
    }

    @ParameterizedTest
    @MethodSource("alwaysConnectedEngines")
    @DisplayName("존재하지 않는 참여자를 조회하면 예외가 발생한다")
    void prizeOfUnknownName(LadderEngine engine) {
        LadderResult result = engine.run(NAMES, PRIZES, 1);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> result.prizeOf("unknown"));
    }

    @ParameterizedTest
    @MethodSource("alwaysConnectedEngines")
    @DisplayName("실행 결과 개수가 참여자 수와 다르면 예외가 발생한다")
    void mismatchedPrizeCount(LadderEngine engine) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> engine.run(NAMES, List.of("꽝", "5000"), 1));
    }
}