package nextstep.ladder.enginecore;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Height {

    private static final int MINIMUM_VALUE = 1;

    private final int value;

    public Height(int value) {
        validateMinimum(value);
        this.value = value;
    }

    private void validateMinimum(int value) {
        if (value < MINIMUM_VALUE) {
            throw new IllegalArgumentException("사다리 높이는 " + MINIMUM_VALUE + " 이상이어야 합니다.");
        }
    }

    public <T> List<T> generateLines(Supplier<T> lineSupplier) {
        return Stream.generate(lineSupplier)
                .limit(value)
                .toList();
    }
}