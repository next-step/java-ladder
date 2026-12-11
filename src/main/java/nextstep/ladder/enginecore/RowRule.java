package nextstep.ladder.enginecore;

import java.util.function.IntPredicate;
import java.util.stream.IntStream;

public class RowRule {

    private RowRule() {
    }

    public static void validateNoOverlap(int width, IntPredicate connectedAt) {
        boolean overlapped = IntStream.range(1, width)
                .anyMatch(point -> connectedAt.test(point - 1) && connectedAt.test(point));
        if (overlapped) {
            throw new IllegalArgumentException("가로 라인은 연속으로 겹칠 수 없습니다.");
        }
    }
}