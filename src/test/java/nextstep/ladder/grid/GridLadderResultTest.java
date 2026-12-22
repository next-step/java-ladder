package nextstep.ladder.grid;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class GridLadderResultTest {

    @DisplayName("이름으로 실행 결과를 알려 준다. (pobi=꽝, honux=3000 에서 \"honux\" → \"3000\" / \"없는이\" → 예외) (Q25)")
    @Test
    public void test_1() {
        GridLadderResult result = new GridLadderResult(pobiAndHonux());

        assertThat(result.prizeOf("honux")).isEqualTo("3000");
        assertThatThrownBy(() -> result.prizeOf("없는이"))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("전체 결과를 참여자 순서대로 문자열로 알려 준다. (pobi=꽝, honux=3000 → {pobi=꽝, honux=3000})")
    @Test
    public void test_2() {
        GridLadderResult result = new GridLadderResult(pobiAndHonux());

        assertThat(result.toStrings()).containsExactly(entry("pobi", "꽝"), entry("honux", "3000"));
    }

    private Map<String, String> pobiAndHonux() {
        Map<String, String> results = new LinkedHashMap<>();
        results.put("pobi", "꽝");
        results.put("honux", "3000");
        return results;
    }
}
