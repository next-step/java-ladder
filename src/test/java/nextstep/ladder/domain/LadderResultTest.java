package nextstep.ladder.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

public class LadderResultTest {

    @DisplayName("이름으로 실행 결과를 찾는다. (pobi→꽝, honux→3000 에서 honux → 3000)")
    @Test
    public void test_1() {
        LadderResult ladderResult = new LadderResult(pobiAndHonux());

        assertThat(ladderResult.prizeOf(new Name("honux"))).isEqualTo(new Prize("3000"));
    }

    @DisplayName("참여자가 아닌 이름이면 예외 (pobi→꽝 에서 crong → 실패) (직접 정한 부분, Q25)")
    @Test
    public void test_2() {
        LadderResult ladderResult = new LadderResult(pobiAndHonux());

        assertThatThrownBy(() -> ladderResult.prizeOf(new Name("crong")))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("전체 결과를 참여자 순서대로 알려 준다. (pobi→꽝, honux→3000 → {pobi=꽝, honux=3000})")
    @Test
    public void test_3() {
        LadderResult ladderResult = new LadderResult(pobiAndHonux());

        assertThat(ladderResult.toMap())
                .containsExactly(entry(new Name("pobi"), new Prize("꽝")), entry(new Name("honux"), new Prize("3000")));
    }

    private Map<Name, Prize> pobiAndHonux() {
        Map<Name, Prize> results = new LinkedHashMap<>();
        results.put(new Name("pobi"), new Prize("꽝"));
        results.put(new Name("honux"), new Prize("3000"));
        return results;
    }
}
