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
}
