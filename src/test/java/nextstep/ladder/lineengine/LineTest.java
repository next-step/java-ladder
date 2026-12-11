package nextstep.ladder.lineengine;

import static nextstep.ladder.lineengine.Point.CONNECTED;
import static nextstep.ladder.lineengine.Point.DISCONNECTED;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import nextstep.ladder.enginecore.Position;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LineTest {

    @Test
    @DisplayName("참여자 수보다 1 적은 지점을 가진 한 층을 생성한다")
    void createWithGenerator() {
        Line line = new Line(4, () -> DISCONNECTED);

        assertThat(line).isEqualTo(new Line(DISCONNECTED, DISCONNECTED, DISCONNECTED));
    }

    @Test
    @DisplayName("최소 참여자 2명이면 지점 1개를 가진 한 층을 생성한다")
    void createWithMinimumParticipants() {
        Line line = new Line(2, () -> CONNECTED);

        assertThat(line).isEqualTo(new Line(CONNECTED));
    }

    @Test
    @DisplayName("직전 지점에 가로 라인이 있으면 현재 지점에는 라인을 놓지 않는다")
    void createWithoutOverlap() {
        Line line = new Line(4, () -> CONNECTED);

        assertThat(line).isEqualTo(new Line(CONNECTED, DISCONNECTED, CONNECTED));
    }

    @Test
    @DisplayName("가로 라인이 연속으로 겹치면 예외가 발생한다")
    void createWithOverlappedPoints() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Line(CONNECTED, CONNECTED, DISCONNECTED));
    }

    @Test
    @DisplayName("각 지점의 가로 라인 유무를 제공한다")
    void points() {
        Line line = new Line(CONNECTED, DISCONNECTED, CONNECTED);

        assertThat(line.points()).containsExactly(CONNECTED, DISCONNECTED, CONNECTED);
    }

    @Test
    @DisplayName("왼쪽 지점에 가로 라인이 있으면 왼쪽으로 이동한다")
    void moveLeft() {
        Line line = new Line(CONNECTED);

        assertThat(line.move(new Position(1))).isEqualTo(new Position(0));
    }

    @Test
    @DisplayName("오른쪽 지점에 가로 라인이 있으면 오른쪽으로 이동한다")
    void moveRight() {
        Line line = new Line(CONNECTED);

        assertThat(line.move(new Position(0))).isEqualTo(new Position(1));
    }

    @Test
    @DisplayName("양쪽에 가로 라인이 없으면 제자리에 머문다")
    void stay() {
        Line line = new Line(DISCONNECTED, CONNECTED);

        assertThat(line.move(new Position(0))).isEqualTo(new Position(0));
    }
}