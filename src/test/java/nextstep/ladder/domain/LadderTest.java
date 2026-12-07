package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LadderTest {

    @DisplayName("참여자 수와 높이로 높이만큼 줄을 가진 사다리를 만든다. (4명, 높이 5, 항상 false 전략 → 줄 5개, 각 false,false,false)")
    @Test
    public void test_1() {
        Ladder ladder = new Ladder(4, new Height(5), () -> false);

        Line emptyLine = new Line(List.of(false, false, false));
        assertThat(ladder).isEqualTo(new Ladder(Collections.nCopies(5, emptyLine)));
    }

    @DisplayName("사다리를 줄마다 가로 라인 여부 목록으로 바꾼다. (2명, 높이 2, 항상 true 전략 → [[true], [true]])")
    @Test
    public void test_2() {
        Ladder ladder = new Ladder(2, new Height(2), () -> true);

        assertThat(ladder.toPoints()).containsExactly(List.of(true), List.of(true));
    }

    @DisplayName("줄이 하나도 없으면 예외 ([] → 실패) (직접 정한 부분)")
    @Test
    public void test_3() {
        assertThatThrownBy(() -> new Ladder(List.of()))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("줄마다 폭이 다르면 예외 ([true] 와 [true, false] → 실패) (직접 정한 부분)")
    @Test
    public void test_4() {
        List<Line> lines = List.of(new Line(List.of(true)), new Line(List.of(true, false)));

        assertThatThrownBy(() -> new Ladder(lines))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("사다리 폭(기둥 수)을 알려 준다. (4명, 높이 2 → 4)")
    @Test
    public void test_5() {
        Ladder ladder = new Ladder(4, new Height(2), () -> false);

        assertThat(ladder.width()).isEqualTo(4);
    }
}
