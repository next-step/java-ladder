package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RowRuleTest {

    @Test
    @DisplayName("가로 라인이 연속으로 겹치지 않으면 통과한다")
    void validateNoOverlap() {
        List<Boolean> points = List.of(true, false, true);

        assertThatCode(() -> RowRule.validateNoOverlap(points.size(), points::get))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("가로 라인이 연속으로 겹치면 예외가 발생한다")
    void validateOverlapped() {
        List<Boolean> points = List.of(true, true, false);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> RowRule.validateNoOverlap(points.size(), points::get));
    }

    @Test
    @DisplayName("자료구조와 무관하게 인덱스 조회만 있으면 검증할 수 있다")
    void validateWithAnyRepresentation() {
        Set<Integer> rungRow = Set.of(0, 1);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> RowRule.validateNoOverlap(2, rungRow::contains));
    }
}