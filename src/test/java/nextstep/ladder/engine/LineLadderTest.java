package nextstep.ladder.engine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LineLadderTest {

    @DisplayName("폭과 높이로 높이만큼 줄을 가진 사다리를 만든다. (폭 4, 높이 5, 항상 false 전략 → 줄 5개, 각 false,false,false)")
    @Test
    public void test_1() {
        LineLadder ladder = new LineLadder(4, new Height(5), () -> false);

        Line emptyLine = new Line(false, false, false);
        assertThat(ladder).isEqualTo(new LineLadder(Collections.nCopies(5, emptyLine)));
    }

    @DisplayName("사다리를 줄마다 가로 라인 여부 목록으로 바꾼다. (폭 2, 높이 2, 항상 true 전략 → [[true], [true]])")
    @Test
    public void test_2() {
        LineLadder ladder = new LineLadder(2, new Height(2), () -> true);

        assertThat(ladder.toBridges()).containsExactly(List.of(true), List.of(true));
    }

    @DisplayName("줄이 하나도 없으면 예외 ([] → 실패) (직접 정한 부분)")
    @Test
    public void test_3() {
        assertThatThrownBy(() -> new LineLadder(List.of()))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("줄마다 폭이 다르면 예외 ([true] 와 [true, false] → 실패) (직접 정한 부분)")
    @Test
    public void test_4() {
        List<Line> lines = List.of(new Line(true), new Line(true, false));

        assertThatThrownBy(() -> new LineLadder(lines))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("사다리 폭(기둥 수)을 알려 준다. (폭 4, 높이 2 → 4)")
    @Test
    public void test_5() {
        LineLadder ladder = new LineLadder(4, new Height(2), () -> false);

        assertThat(ladder.width()).isEqualTo(4);
    }

    @DisplayName("시작 위치에서 사다리를 끝까지 타고 도착 위치를 알려 준다. (요구사항 예시 사다리: 0 → 0 / 1 → 3 / 2 → 2 / 3 → 1)")
    @Test
    public void test_6() {
        LineLadder ladder = new LineLadder(List.of(
                new Line(true, false, true),
                new Line(false, true, false),
                new Line(true, false, false),
                new Line(false, true, false),
                new Line(true, false, true)));

        assertThat(ladder.move(0)).isEqualTo(0);
        assertThat(ladder.move(1)).isEqualTo(3);
        assertThat(ladder.move(2)).isEqualTo(2);
        assertThat(ladder.move(3)).isEqualTo(1);
    }
}
