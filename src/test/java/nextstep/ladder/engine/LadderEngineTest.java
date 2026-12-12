package nextstep.ladder.engine;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.entry;

import java.util.List;
import nextstep.ladder.domainengine.DomainLadderEngine;
import nextstep.ladder.domainengine.DomainLadderGame;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LadderEngineTest {

    // 검증할 엔진을 교체하려면 아래 두 메서드만 바꾼다 (프로덕션의 팩토리 한 줄 교체와 동일)
    private LadderEngine engine() {
        return new DomainLadderEngine();
    }

    private LadderGame fixedGame(List<String> names, List<String> prizes, List<List<Boolean>> rows) {
        return new DomainLadderGame(names, prizes, rows);
    }

    private static final List<String> NAMES = List.of("pobi", "honux", "crong", "jk");
    private static final List<String> PRIZES = List.of("꽝", "5000", "꽝", "3000");

    // |-----|     |-----|
    // |     |-----|     |
    private static final List<List<Boolean>> FIXED_ROWS = List.of(
            List.of(true, false, true),
            List.of(false, true, false));

    @Test
    @DisplayName("이름·상품·높이로 게임을 생성하면 입력 순서와 사다리 크기가 유지된다")
    void create() {
        LadderGame game = engine().create(NAMES, PRIZES, 5);

        assertThat(game.names()).containsExactly("pobi", "honux", "crong", "jk");
        assertThat(game.prizes()).containsExactly("꽝", "5000", "꽝", "3000");
        assertThat(game.rows()).hasSize(5);
        assertThat(game.rows()).allSatisfy(row -> assertThat(row).hasSize(3));
    }

    @Test
    @DisplayName("생성된 사다리의 가로대는 연속으로 겹치지 않는다")
    void noOverlappedRungs() {
        LadderGame game = engine().create(NAMES, PRIZES, 100);

        assertThat(game.rows()).allSatisfy(row -> {
            for (int point = 1; point < row.size(); point++) {
                assertThat(row.get(point - 1) && row.get(point)).isFalse();
            }
        });
    }

    @Test
    @DisplayName("가로대를 만나면 좌우로 이동해 도착한 위치의 상품을 반환한다")
    void prizeOf() {
        LadderGame game = fixedGame(NAMES, PRIZES, FIXED_ROWS);

        assertThat(game.prizeOf("pobi")).isEqualTo("꽝");
        assertThat(game.prizeOf("crong")).isEqualTo("3000");
        assertThat(game.prizeOf("jk")).isEqualTo("5000");
    }

    @Test
    @DisplayName("전체 결과를 참여자 순서대로 제공한다")
    void allResults() {
        LadderGame game = fixedGame(NAMES, PRIZES, FIXED_ROWS);

        assertThat(game.allResults()).containsExactly(
                entry("pobi", "꽝"),
                entry("honux", "꽝"),
                entry("crong", "3000"),
                entry("jk", "5000"));
    }

    @Test
    @DisplayName("무작위 사다리라도 결과 조회는 몇 번을 호출해도 같다")
    void resultIsRepeatable() {
        LadderGame game = engine().create(NAMES, PRIZES, 5);

        assertThat(game.allResults()).isEqualTo(game.allResults());
    }

    @Test
    @DisplayName("없는 이름으로 조회하면 예외가 발생한다")
    void prizeOfUnknownName() {
        LadderGame game = fixedGame(NAMES, PRIZES, FIXED_ROWS);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> game.prizeOf("없는이"));
    }

    @Test
    @DisplayName("상품 개수가 참여자 수와 다르면 예외가 발생한다")
    void createWithMismatchedPrizeCount() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> engine().create(NAMES, List.of("꽝", "5000"), 5));
    }

    @Test
    @DisplayName("참여자가 1명이면 예외가 발생한다")
    void createWithSingleParticipant() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> engine().create(List.of("pobi"), List.of("꽝"), 5));
    }

    @Test
    @DisplayName("참여자가 2명이면 생성된다")
    void createWithMinimumParticipants() {
        assertThatCode(() -> engine().create(List.of("pobi", "honux"), List.of("꽝", "5000"), 5))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("높이가 0이면 예외가 발생한다")
    void createWithZeroHeight() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> engine().create(NAMES, PRIZES, 0));
    }

    @Test
    @DisplayName("높이가 1이면 생성된다")
    void createWithMinimumHeight() {
        assertThatCode(() -> engine().create(NAMES, PRIZES, 1))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("이름이 5글자를 넘으면 예외가 발생한다")
    void createWithTooLongName() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> engine().create(List.of("여섯글자이름", "pobi"), List.of("꽝", "5000"), 5));
    }

    @Test
    @DisplayName("가로대가 연속으로 겹치면 예외가 발생한다")
    void createWithOverlappedRungs() {
        List<List<Boolean>> overlappedRows = List.of(List.of(true, true, false));

        assertThatIllegalArgumentException()
                .isThrownBy(() -> fixedGame(NAMES, PRIZES, overlappedRows));
    }
}