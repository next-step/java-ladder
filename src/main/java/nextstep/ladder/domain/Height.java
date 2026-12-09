package nextstep.ladder.domain;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Height {

    private static final int MINIMUM = 1;

    private final int value;

    public Height(String value) {
        this(Integer.parseInt(value));
    }

    public Height(int value) {
        if (value < MINIMUM) {
            throw new IllegalArgumentException("높이는 " + MINIMUM + " 이상이어야 합니다.");
        }
        this.value = value;
    }

    public <T> List<T> copies(Supplier<T> supplier) {
        return Stream.generate(supplier)
                .limit(value)
                .toList();
    }
}
