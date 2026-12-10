package nextstep.ladder.engine;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class LadderTest {

    static Stream<Ladder> ladders() {
        return Stream.of(
                new LineLadder(requirementExampleLines()),
                new ArrivalLadder(new LineLadder(requirementExampleLines())));
    }

    private static List<Line> requirementExampleLines() {
        return List.of(
                new Line(true, false, true),
                new Line(false, true, false),
                new Line(true, false, false),
                new Line(false, true, false),
                new Line(true, false, true));
    }

    @DisplayName("사다리 폭(기둥 수)을 알려 준다. (요구사항 예시 사다리 → 4)")
    @ParameterizedTest
    @MethodSource("ladders")
    public void test_1(Ladder ladder) {
        assertThat(ladder.width()).isEqualTo(4);
    }

    @DisplayName("시작 위치에서 끝까지 타고 도착 위치를 알려 준다. (요구사항 예시 사다리: 0 → 0 / 1 → 3 / 2 → 2 / 3 → 1)")
    @ParameterizedTest
    @MethodSource("ladders")
    public void test_2(Ladder ladder) {
        assertThat(ladder.move(0)).isEqualTo(0);
        assertThat(ladder.move(1)).isEqualTo(3);
        assertThat(ladder.move(2)).isEqualTo(2);
        assertThat(ladder.move(3)).isEqualTo(1);
    }

    @DisplayName("줄마다 가로 라인 여부를 알려 준다. (요구사항 예시 사다리 → [[true,false,true], [false,true,false], [true,false,false], [false,true,false], [true,false,true]])")
    @ParameterizedTest
    @MethodSource("ladders")
    public void test_3(Ladder ladder) {
        assertThat(ladder.toBridges()).containsExactly(
                List.of(true, false, true),
                List.of(false, true, false),
                List.of(true, false, false),
                List.of(false, true, false),
                List.of(true, false, true));
    }
}
