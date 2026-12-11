package nextstep.ladder.rungengine;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;

class RandomRungRowGeneratorTest {

    private final RungRowGenerator generator = new RandomRungRowGenerator();

    @RepeatedTest(100)
    @DisplayName("모든 줄에 가로대가 최소 1개 보장된다")
    void guaranteeAtLeastOneRung() {
        RungRow rungRow = generator.generateRow(4);

        assertThat(rungRow.render().connections()).contains(true);
    }

    @RepeatedTest(100)
    @DisplayName("생성된 줄은 항상 RungRow의 불변식(겹침·범위)을 지킨다")
    void generatedRowIsAlwaysValid() {
        assertThatCode(() -> generator.generateRow(5))
                .doesNotThrowAnyException();
    }
}