package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PrizesTest {

    @Test
    @DisplayName("Prize 목록으로 실행 결과들을 생성한다")
    void create() {
        List<Prize> prizes = List.of(new Prize("꽝"), new Prize("5000"));

        assertThatCode(() -> new Prizes(prizes))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("쉼표로 구분된 문자열로 실행 결과들을 생성한다")
    void createFromCommaSeparatedValue() {
        Prizes prizes = new Prizes("꽝, 5000 ,꽝,3000");

        assertThat(prizes).isEqualTo(new Prizes(
                new Prize("꽝"), new Prize("5000"), new Prize("꽝"), new Prize("3000")));
    }

    @Test
    @DisplayName("위치의 실행 결과를 제공한다")
    void prizeAt() {
        Prizes prizes = new Prizes("꽝,5000,3000");

        assertThat(prizes.prizeAt(new Position(1))).isEqualTo(new Prize("5000"));
    }

    @Test
    @DisplayName("결과 개수를 제공한다")
    void count() {
        Prizes prizes = new Prizes("꽝,5000,꽝,3000");

        assertThat(prizes.count()).isEqualTo(4);
    }
}