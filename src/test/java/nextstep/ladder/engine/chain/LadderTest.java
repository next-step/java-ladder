package nextstep.ladder.engine.chain;

import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Players;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class LadderTest {

    private static final String NAMES = "pobi,honux,crong,jk";
    private static final Players PLAYERS = new Players(NAMES);

    @DisplayName("사다리는 입력받은 높이만큼의 줄을 가진다")
    @ParameterizedTest(name = "높이 {0}")
    @ValueSource(ints = {1, 5, 10})
    void heightFollowsInput(int height) {
        Ladder ladder = new Ladder(PLAYERS, new Height(height), () -> true);

        assertThat(ladder.lines()).hasSize(height);
    }

    @DisplayName("사다리의 모든 줄은 같은 수의 방향을 가진다")
    @Test
    void allLinesHaveSameWidth() {
        Ladder ladder = new Ladder(PLAYERS, new Height(5), () -> true);

        assertThat(ladder.lines())
                .allSatisfy(line -> assertThat(line.size()).isEqualTo(PLAYERS.count()));
    }

    @DisplayName("이름 문자열과 높이로도 사다리를 만든다")
    @Test
    void createFromNames() {
        Ladder ladder = new Ladder(NAMES, 5, () -> true);

        assertThat(ladder.lines()).hasSize(5);
        assertThat(ladder.lines()).allSatisfy(line -> assertThat(line.size()).isEqualTo(4));
    }

    @DisplayName("사다리를 타고 도착한 자리의 상품을 돌려준다")
    @Test
    void play() {
        Ladder ladder = new Ladder(NAMES, 1, () -> true);

        GameResult result = ladder.play(new Prizes("꽝,5000,꽝,3000"));

        assertThat(result.find(new Name("pobi"))).isEqualTo(new Prize("5000"));
        assertThat(result.find(new Name("honux"))).isEqualTo(new Prize("꽝"));
        assertThat(result.find(new Name("crong"))).isEqualTo(new Prize("3000"));
        assertThat(result.find(new Name("jk"))).isEqualTo(new Prize("꽝"));
    }

    @DisplayName("발판이 없으면 자기 자리의 상품을 받는다")
    @Test
    void playWithoutRungs() {
        Ladder ladder = new Ladder(NAMES, 5, () -> false);

        GameResult result = ladder.play(new Prizes("꽝,5000,꽝,3000"));

        assertThat(result.find(new Name("pobi"))).isEqualTo(new Prize("꽝"));
        assertThat(result.find(new Name("honux"))).isEqualTo(new Prize("5000"));
        assertThat(result.find(new Name("jk"))).isEqualTo(new Prize("3000"));
    }

    @DisplayName("같은 줄을 두 번 타면 제자리로 돌아온다")
    @Test
    void playTwoLines() {
        Ladder ladder = new Ladder(NAMES, 2, () -> true);

        GameResult result = ladder.play(new Prizes("꽝,5000,꽝,3000"));

        assertThat(result.find(new Name("pobi"))).isEqualTo(new Prize("꽝"));
        assertThat(result.find(new Name("honux"))).isEqualTo(new Prize("5000"));
        assertThat(result.find(new Name("jk"))).isEqualTo(new Prize("3000"));
    }

    @DisplayName("참여자 수와 실행 결과 수가 다르면 예외가 발생한다")
    @Test
    void countMismatch() {
        Ladder ladder = new Ladder(NAMES, 5, () -> true);

        assertThatThrownBy(() -> ladder.play(new Prizes("꽝,5000,꽝")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("전체 결과는 참여자 입력 순서를 지킨다")
    @Test
    void keepsInputOrder() {
        Ladder ladder = new Ladder(NAMES, 5, () -> true);

        GameResult result = ladder.play(new Prizes("꽝,5000,꽝,3000"));

        assertThat(result.all().keySet()).containsExactly(
                new Name("pobi"), new Name("honux"), new Name("crong"), new Name("jk"));
    }
}
