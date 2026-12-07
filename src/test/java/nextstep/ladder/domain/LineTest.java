package nextstep.ladder.domain;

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
        assertThatCode(() -> new Line(List.of(true, false, true)))
                .doesNotThrowAnyException();
    }

    @DisplayName("가로 라인이 이웃해서 겹치면 예외 (true,true,false → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new Line(List.of(true, true, false)))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("참여자 수와 생성 전략으로 참여자 수 - 1 칸의 줄을 만든다. (4명, 항상 false 전략 → false,false,false)")
    @Test
    public void test_3() {
        Line line = new Line(4, () -> false);

        assertThat(line).isEqualTo(new Line(List.of(false, false, false)));
    }

    @DisplayName("전략이 가로 라인을 놓으라고 해도 바로 왼쪽에 라인이 있으면 비운다. (4명, 항상 true 전략 → true,false,true)")
    @Test
    public void test_4() {
        Line line = new Line(4, () -> true);

        assertThat(line).isEqualTo(new Line(List.of(true, false, true)));
    }

    @DisplayName("줄을 가로 라인 여부 목록으로 바꾼다. (true,false,true → [true, false, true])")
    @Test
    public void test_5() {
        Line line = new Line(List.of(true, false, true));

        assertThat(line.toPoints()).containsExactly(true, false, true);
    }

    @DisplayName("줄의 폭(기둥 수)을 알려 준다. (true,false,true → 4)")
    @Test
    public void test_6() {
        Line line = new Line(List.of(true, false, true));

        assertThat(line.width()).isEqualTo(4);
    }

    @DisplayName("가로 칸이 하나도 없으면(기둥 1개 이하) 예외 ([] → 실패) (직접 정한 부분)")
    @Test
    public void test_7() {
        assertThatThrownBy(() -> new Line(List.of()))
                .isInstanceOf(RuntimeException.class);
    }
}
