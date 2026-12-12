package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MatchingResultTest {

    @Test
    @DisplayName("시작 위치와 도착 위치가 0부터 n-1까지의 순열로 매핑되면 생성된다")
    void create() {
        assertThatCode(() -> new MatchingResult(2, 0, 3, 1))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("도착 위치가 중복되면 예외가 발생한다")
    void createWithDuplicatedEndPosition() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new MatchingResult(1, 1, 2));
    }

    @Test
    @DisplayName("도착 위치가 범위를 벗어나면 예외가 발생한다")
    void createWithOutOfRangeEndPosition() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new MatchingResult(0, 1, 3));
    }

    @Test
    @DisplayName("시작 위치의 도착 위치를 제공한다")
    void endPositionOf() {
        MatchingResult matchingResult = new MatchingResult(2, 0, 1);

        assertThat(matchingResult.endPositionOf(new Position(0))).isEqualTo(new Position(2));
    }

    @Test
    @DisplayName("존재하지 않는 시작 위치를 조회하면 예외가 발생한다")
    void endPositionOfUnknownStartPosition() {
        MatchingResult matchingResult = new MatchingResult(1, 0);

        assertThatIllegalArgumentException()
                .isThrownBy(() -> matchingResult.endPositionOf(new Position(2)));
    }

    @Test
    @DisplayName("매핑 개수를 제공한다")
    void count() {
        MatchingResult matchingResult = new MatchingResult(1, 0, 2);

        assertThat(matchingResult.count()).isEqualTo(3);
    }
}