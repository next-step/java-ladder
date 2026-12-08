package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PointTest {

    @DisplayName("왼쪽·오른쪽 가로 라인 여부로 기둥을 만든다. (false,true / true,false / false,false → 성공)")
    @Test
    public void test_1() {
        assertThatCode(() -> {
            new Point(false, true);
            new Point(true, false);
            new Point(false, false);
        }).doesNotThrowAnyException();
    }

    @DisplayName("양쪽에 가로 라인이 모두 있으면 예외 (true,true → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Point(true, true))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("왼쪽·오른쪽 가로 라인 여부를 알려 준다. (false,true → 왼쪽 없음, 오른쪽 있음)")
    @Test
    public void test_3() {
        Point point = new Point(false, true);

        assertThat(point.hasLeft()).isFalse();
        assertThat(point.hasRight()).isTrue();
    }

    @DisplayName("다음 기둥과 맞물리는지 알려 준다. (false,true 와 true,false → 맞물림 / false,true 와 false,false → 안 맞물림)")
    @Test
    public void test_4() {
        Point point = new Point(false, true);

        assertThat(point.matchesNext(new Point(true, false))).isTrue();
        assertThat(point.matchesNext(new Point(false, false))).isFalse();
    }

    @DisplayName("다음 기둥을 만든다. 내 오른쪽 라인이 다음 기둥의 왼쪽 라인이 되고, 오른쪽 라인이 있으면 전략에 묻지 않고 비운다. (false,true + 항상 true 전략 → true,false / false,false + 항상 true 전략 → false,true)")
    @Test
    public void test_5() {
        assertThat(new Point(false, true).next(() -> true)).isEqualTo(new Point(true, false));
        assertThat(new Point(false, false).next(() -> true)).isEqualTo(new Point(false, true));
    }

    @DisplayName("마지막 기둥을 만든다. 오른쪽 라인은 없다. (false,true → true,false / false,false → false,false)")
    @Test
    public void test_6() {
        assertThat(new Point(false, true).last()).isEqualTo(new Point(true, false));
        assertThat(new Point(false, false).last()).isEqualTo(new Point(false, false));
    }

    @DisplayName("왼쪽 라인이 있는 기둥에서는 왼쪽으로 한 칸 간다. (true,false 기둥, 위치 2 → 1)")
    @Test
    public void test_7() {
        Point point = new Point(true, false);

        assertThat(point.move(2)).isEqualTo(1);
    }

    @DisplayName("오른쪽 라인이 있는 기둥에서는 오른쪽으로 한 칸 간다. (false,true 기둥, 위치 1 → 2)")
    @Test
    public void test_8() {
        Point point = new Point(false, true);

        assertThat(point.move(1)).isEqualTo(2);
    }

    @DisplayName("라인이 없는 기둥에서는 그대로 내려간다. (false,false 기둥, 위치 1 → 1)")
    @Test
    public void test_9() {
        Point point = new Point(false, false);

        assertThat(point.move(1)).isEqualTo(1);
    }
}
