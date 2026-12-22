package nextstep.ladder.grid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class EntriesTest {

    @DisplayName("이름 수와 실행 결과 수가 다르면 예외 (\"pobi,honux\" + \"꽝\" → 실패)")
    @Test
    public void test_1() {
        assertThatThrownBy(() -> new Entries(List.of("pobi", "honux"), List.of("꽝")))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("격자를 타서 이름별 실행 결과를 만든다. (요구사항 예시 격자 → pobi=꽝, honux=3000, crong=꽝, jk=5000)")
    @Test
    public void test_2() {
        Entries entries = new Entries(List.of("pobi", "honux", "crong", "jk"), List.of("꽝", "5000", "꽝", "3000"));
        GridLadder ladder = new GridLadder(new boolean[][]{
                {true, false, true},
                {false, true, false},
                {true, false, false},
                {false, true, false},
                {true, false, true}});

        GridLadderResult result = entries.match(ladder);

        assertThat(result.toStrings()).containsExactly(
                entry("pobi", "꽝"),
                entry("honux", "3000"),
                entry("crong", "꽝"),
                entry("jk", "5000"));
    }
}
