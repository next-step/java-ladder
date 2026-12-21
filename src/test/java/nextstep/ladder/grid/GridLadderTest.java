package nextstep.ladder.grid;

import nextstep.ladder.engine.BridgeStrategy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class GridLadderTest {

    @DisplayName("격자로 사다리를 만든다. ({{true,false,true}, {false,true,false}} → 성공)")
    @Test
    public void test_1() {
        assertThatCode(() -> new GridLadder(new boolean[][]{{true, false, true}, {false, true, false}}))
                .doesNotThrowAnyException();
    }

    @DisplayName("이웃한 칸에 연달아 가로 라인이 있으면 예외 ({{true,true,false}} → 실패)")
    @Test
    public void test_2() {
        assertThatThrownBy(() -> new GridLadder(new boolean[][]{{true, true, false}}))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("행마다 칸 수가 다르면 예외 ({{true,false,true}, {false,true}} → 실패)")
    @Test
    public void test_3() {
        assertThatThrownBy(() -> new GridLadder(new boolean[][]{{true, false, true}, {false, true}}))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("폭·높이·전략으로 격자를 만든다. (폭 4, 높이 2, 항상 true → [[true,false,true], [true,false,true]])")
    @Test
    public void test_4() {
        GridLadder ladder = new GridLadder(4, 2, () -> true);

        assertThat(ladder.toBridges()).containsExactly(List.of(true, false, true), List.of(true, false, true));
    }

    @DisplayName("위 행·왼쪽 칸부터 묻고 왼쪽 칸에 라인이 있으면 묻지 않는다. (폭 4, 높이 1, false·true 순서 → [[false,true,false]]) (Q56)")
    @Test
    public void test_5() {
        GridLadder ladder = new GridLadder(4, 1, answersInOrder(false, true));

        assertThat(ladder.toBridges()).containsExactly(List.of(false, true, false));
    }

    @DisplayName("폭이 2 미만이거나 높이가 1 미만이면 예외 (폭 1, 높이 0 → 실패)")
    @Test
    public void test_6() {
        assertThatThrownBy(() -> new GridLadder(1, 2, () -> true))
                .isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> new GridLadder(4, 0, () -> true))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("시작 위치에서 끝까지 타고 도착 위치를 알려 준다. (요구사항 예시 격자: 0 → 0 / 1 → 3 / 2 → 2 / 3 → 1)")
    @Test
    public void test_7() {
        GridLadder ladder = requirementExampleLadder();

        assertThat(ladder.move(0)).isEqualTo(0);
        assertThat(ladder.move(1)).isEqualTo(3);
        assertThat(ladder.move(2)).isEqualTo(2);
        assertThat(ladder.move(3)).isEqualTo(1);
    }

    @DisplayName("폭 밖의 위치면 예외 (폭 4: -1, 4 → 실패)")
    @Test
    public void test_8() {
        GridLadder ladder = requirementExampleLadder();

        assertThatThrownBy(() -> ladder.move(-1)).isInstanceOf(RuntimeException.class);
        assertThatThrownBy(() -> ladder.move(4)).isInstanceOf(RuntimeException.class);
    }

    @DisplayName("줄마다 가로 라인 여부를 목록으로 알려 준다. (요구사항 예시 격자 → [[true,false,true], [false,true,false], [true,false,false], [false,true,false], [true,false,true]])")
    @Test
    public void test_9() {
        GridLadder ladder = requirementExampleLadder();

        assertThat(ladder.toBridges()).containsExactly(
                List.of(true, false, true),
                List.of(false, true, false),
                List.of(true, false, false),
                List.of(false, true, false),
                List.of(true, false, true));
    }

    @DisplayName("만든 뒤 넘겨준 배열을 바꿔도 사다리는 바뀌지 않는다. ({{true,false}} 로 만든 뒤 배열을 {{false,false}} 로 바꿈 → [[true,false]])")
    @Test
    public void test_10() {
        boolean[][] bridges = {{true, false}};
        GridLadder ladder = new GridLadder(bridges);

        bridges[0][0] = false;

        assertThat(ladder.toBridges()).containsExactly(List.of(true, false));
    }

    private GridLadder requirementExampleLadder() {
        return new GridLadder(new boolean[][]{
                {true, false, true},
                {false, true, false},
                {true, false, false},
                {false, true, false},
                {true, false, true}});
    }

    private BridgeStrategy answersInOrder(Boolean... answers) {
        Iterator<Boolean> iterator = List.of(answers).iterator();
        return iterator::next;
    }
}
