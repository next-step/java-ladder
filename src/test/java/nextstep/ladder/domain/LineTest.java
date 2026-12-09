package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LineTest {

    @Test
    @DisplayName("참여자 수보다 1 적은 지점을 가진 한 층을 생성한다")
    void createWithGenerator() {
        Line line = new Line(4, () -> false);

        assertThat(line).isEqualTo(new Line(false, false, false));
    }

    @Test
    @DisplayName("최소 참여자 2명이면 지점 1개를 가진 한 층을 생성한다")
    void createWithMinimumParticipants() {
        Line line = new Line(2, () -> true);

        assertThat(line).isEqualTo(new Line(true));
    }

    @Test
    @DisplayName("직전 지점에 가로 라인이 있으면 현재 지점에는 라인을 놓지 않는다")
    void createWithoutOverlap() {
        Line line = new Line(4, () -> true);

        assertThat(line).isEqualTo(new Line(true, false, true));
    }

    @Test
    @DisplayName("가로 라인이 연속으로 겹치면 예외가 발생한다")
    void createWithOverlappedPoints() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Line(true, true, false));
    }

    @Test
    @DisplayName("각 지점의 가로 라인 유무를 제공한다")
    void points() {
        Line line = new Line(true, false, true);

        assertThat(line.points()).containsExactly(true, false, true);
    }
}