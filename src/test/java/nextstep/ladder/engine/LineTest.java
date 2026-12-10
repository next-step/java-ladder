package nextstep.ladder.engine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LineTest {

    @DisplayName("가로 라인 여부 목록으로 한 줄을 만들 수 있다. (true,false,true → 성공)")
    @Test
    public void test_1() {
        assertThatCode(() -> new Line(true, false, true))
                .doesNotThrowAnyException();
    }

    @DisplayName("가로 라인이 이웃해서 겹치면 예외 (true,true,false → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Line(true, true, false))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("폭과 생성 전략으로 폭 - 1 칸의 줄을 만든다. (폭 4, 항상 false 전략 → false,false,false)")
    @Test
    public void test_3() {
        Line line = new Line(4, () -> false);

        assertThat(line).isEqualTo(new Line(false, false, false));
    }

    @DisplayName("전략이 가로 라인을 놓으라고 해도 바로 왼쪽에 라인이 있으면 비운다. (폭 4, 항상 true 전략 → true,false,true)")
    @Test
    public void test_4() {
        Line line = new Line(4, () -> true);

        assertThat(line).isEqualTo(new Line(true, false, true));
    }

    @DisplayName("줄을 가로 라인 여부 목록으로 바꾼다. (true,false,true → [true, false, true])")
    @Test
    public void test_5() {
        Line line = new Line(true, false, true);

        assertThat(line.toBridges()).containsExactly(true, false, true);
    }

    @DisplayName("줄의 폭(기둥 수)을 알려 준다. (true,false,true → 4)")
    @Test
    public void test_6() {
        Line line = new Line(true, false, true);

        assertThat(line.width()).isEqualTo(4);
    }

    @DisplayName("가로 칸이 하나도 없으면(기둥 1개 이하) 예외 ([] → 실패) (직접 정한 부분)")
    @Test
    public void test_7() {
        assertThatThrownBy(() -> new Line(List.of()))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("기둥 목록으로 한 줄을 만든다. (P(F,T), P(T,F) → 성공)")
    @Test
    public void test_8() {
        List<Point> points = List.of(new Point(false, true), new Point(true, false));

        assertThatCode(() -> new Line(points))
                .doesNotThrowAnyException();
    }

    @DisplayName("이웃한 기둥끼리 맞물리지 않으면 예외 (P(F,T), P(F,F) → 실패)")
    @Test
    public void test_9() {
        List<Point> points = List.of(new Point(false, true), new Point(false, false));

        assertThatThrownBy(() -> new Line(points))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("첫 기둥에 왼쪽 라인이 있거나 마지막 기둥에 오른쪽 라인이 있으면 예외 (P(T,F), P(F,F) → 실패 / P(F,F), P(F,T) → 실패)")
    @Test
    public void test_10() {
        List<Point> leftEdge = List.of(new Point(true, false), new Point(false, false));
        List<Point> rightEdge = List.of(new Point(false, false), new Point(false, true));

        assertThatThrownBy(() -> new Line(leftEdge))
                .isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> new Line(rightEdge))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("생성 전략으로 만든 줄도 기둥 목록으로 같다. (폭 4, 항상 true 전략 → P(F,T), P(T,F), P(F,T), P(T,F))")
    @Test
    public void test_11() {
        Line line = new Line(4, () -> true);

        List<Point> points = List.of(
                new Point(false, true), new Point(true, false),
                new Point(false, true), new Point(true, false));
        assertThat(line).isEqualTo(new Line(points));
    }

    @DisplayName("위치에서 한 줄 내려간 위치를 알려 준다. (true,false,true 줄: 0 → 1 / 1 → 0 / 2 → 3 / 3 → 2)")
    @Test
    public void test_12() {
        Line line = new Line(true, false, true);

        assertThat(line.move(0)).isEqualTo(1);
        assertThat(line.move(1)).isEqualTo(0);
        assertThat(line.move(2)).isEqualTo(3);
        assertThat(line.move(3)).isEqualTo(2);
    }

    @DisplayName("폭 밖의 위치면 예외 (true,false,true 줄: -1, 4 → 실패) (직접 정한 부분, Q26)")
    @Test
    public void test_13() {
        Line line = new Line(true, false, true);

        assertThatThrownBy(() -> line.move(-1))
                .isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> line.move(4))
                .isInstanceOf(RuntimeException.class);
    }
}
