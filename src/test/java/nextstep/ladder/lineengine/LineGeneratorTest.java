package nextstep.ladder.lineengine;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LineGeneratorTest {

    @Test
    @DisplayName("가로 라인 배치 여부를 결정하는 구현체로 대체할 수 있다")
    void replaceableImplementation() {
        LineGenerator alwaysConnected = () -> Point.CONNECTED;

        assertThat(alwaysConnected.generate()).isEqualTo(Point.CONNECTED);
    }

    @Test
    @DisplayName("RandomLineGenerator는 배치함과 배치하지 않음을 모두 생성한다")
    void generateRandomly() {
        LineGenerator randomLineGenerator = new RandomLineGenerator();

        Set<Point> generated = Stream.generate(randomLineGenerator::generate)
                .limit(1000)
                .collect(Collectors.toSet());

        assertThat(generated).containsExactlyInAnyOrder(Point.CONNECTED, Point.DISCONNECTED);
    }
}