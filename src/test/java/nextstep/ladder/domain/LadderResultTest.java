package nextstep.ladder.domain;

import nextstep.ladder.dto.PlayerResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LadderResultTest {

    @DisplayName("이름으로 실행 결과를 찾아 출력 자료로 바꾼다. (pobi→꽝, honux→3000 에서 honux → PlayerResult(honux, 3000))")
    @Test
    public void test_1() {
        LadderResult ladderResult = new LadderResult(pobiAndHonux());

        assertThat(ladderResult.toPlayerResult(new Name("honux")))
                .isEqualTo(new PlayerResult("honux", "3000"));
    }

    @DisplayName("참여자가 아닌 이름이면 예외 (pobi→꽝 에서 crong → 실패) (직접 정한 부분, Q25)")
    @Test
    public void test_2() {
        LadderResult ladderResult = new LadderResult(pobiAndHonux());

        assertThatThrownBy(() -> ladderResult.toPlayerResult(new Name("crong")))
                .isInstanceOf(RuntimeException.class);
    }

    @DisplayName("전체 결과를 참여자 순서대로 출력 자료 목록으로 바꾼다. (pobi→꽝, honux→3000 → [PlayerResult(pobi, 꽝), PlayerResult(honux, 3000)])")
    @Test
    public void test_3() {
        LadderResult ladderResult = new LadderResult(pobiAndHonux());

        assertThat(ladderResult.toPlayerResults())
                .containsExactly(new PlayerResult("pobi", "꽝"), new PlayerResult("honux", "3000"));
    }

    private Map<Name, Prize> pobiAndHonux() {
        Map<Name, Prize> results = new LinkedHashMap<>();
        results.put(new Name("pobi"), new Prize("꽝"));
        results.put(new Name("honux"), new Prize("3000"));
        return results;
    }
}
