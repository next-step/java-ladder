package nextstep.ladder.enginecore;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EndPositionsTest {

    @Test
    @DisplayName("0부터 n-1까지의 순열인 도착 위치 목록으로 생성한다")
    void create() {
        assertThatCode(() -> new EndPositions(2, 0, 3, 1))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("도착 위치가 중복되면 예외가 발생한다")
    void createWithDuplicatedPosition() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new EndPositions(1, 1, 2));
    }

    @Test
    @DisplayName("도착 위치가 범위를 벗어나면 예외가 발생한다")
    void createWithOutOfRangePosition() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new EndPositions(0, 1, 3));
    }

    @Test
    @DisplayName("시작 위치의 도착 위치를 제공한다")
    void positionAt() {
        EndPositions endPositions = new EndPositions(2, 0, 1);

        assertThat(endPositions.positionAt(new Position(0))).isEqualTo(new Position(2));
    }
}