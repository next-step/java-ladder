package nextstep.ladder.line;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class LineLadderResultTest {

    @DisplayName("문자열 이름으로 실행 결과를 찾는다. (pobi→꽝, honux→3000 에서 \"honux\" → \"3000\")")
    @Test
    public void test_1() {
        LineLadderResult ladderResult = new LineLadderResult(pobiAndHonux());

        assertThat(ladderResult.prizeOf("honux")).isEqualTo("3000");
    }

    @DisplayName("참여자가 아닌 이름이면 예외 (pobi→꽝, honux→3000 에서 \"없는이\" → 실패) (직접 정한 부분, Q25)")
    @Test
    public void test_2() {
        LineLadderResult ladderResult = new LineLadderResult(pobiAndHonux());

        assertThatThrownBy(() -> ladderResult.prizeOf("없는이"))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("전체 결과를 이름·실행 결과 문자열로 바꾼다. 참여자 순서를 지킨다. (pobi : 꽝, honux : 3000 → {\"pobi\"=\"꽝\", \"honux\"=\"3000\"})")
    @Test
    public void test_3() {
        LineLadderResult ladderResult = new LineLadderResult(pobiAndHonux());

        assertThat(ladderResult.toStrings())
                .containsExactly(entry("pobi", "꽝"), entry("honux", "3000"));
    }

    @DisplayName("이름 규칙에 맞지 않으면 예외 (\"abcdef\" → 실패)")
    @Test
    public void test_4() {
        LineLadderResult ladderResult = new LineLadderResult(pobiAndHonux());

        assertThatThrownBy(() -> ladderResult.prizeOf("abcdef"))
                .isInstanceOf(RuntimeException.class);
    }

    private Map<Name, Prize> pobiAndHonux() {
        Map<Name, Prize> results = new LinkedHashMap<>();
        results.put(new Name("pobi"), new Prize("꽝"));
        results.put(new Name("honux"), new Prize("3000"));
        return results;
    }
}
