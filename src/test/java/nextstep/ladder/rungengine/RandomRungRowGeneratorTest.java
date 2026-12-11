package nextstep.ladder.rungengine;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

class RandomRungRowGeneratorTest {

    private final RungRowGenerator generator = new RandomRungRowGenerator();

    @RepeatedTest(100)
    @DisplayName("모든 줄에 가로대가 최소 1개 보장된다")
    void guaranteeAtLeastOneRung() {
        Set<Integer> rungRow = generator.generateRow(4);

        assertThat(rungRow).isNotEmpty();
    }

    @RepeatedTest(100)
    @DisplayName("가로대는 연속으로 겹치지 않는다")
    void noOverlappedRungs() {
        Set<Integer> rungRow = generator.generateRow(5);

        boolean overlapped = rungRow.stream().anyMatch(rung -> rungRow.contains(rung - 1));
        assertThat(overlapped).isFalse();
    }

    @Test
    @DisplayName("가로대는 0 이상 너비-2 이하의 열에만 놓인다")
    void rungsWithinRange() {
        boolean withinRange = IntStream.range(0, 100)
                .mapToObj(round -> generator.generateRow(4))
                .flatMap(Set::stream)
                .allMatch(rung -> rung >= 0 && rung <= 2);

        assertThat(withinRange).isTrue();
    }
}
