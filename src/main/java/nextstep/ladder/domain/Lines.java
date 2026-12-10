package nextstep.ladder.domain;

import java.util.List;
import java.util.function.Supplier;

public class Lines {

    private final List<Line> values;

    public Lines(Height height, Supplier<Line> lineSupplier) {
        this(height.copies(lineSupplier));
    }

    public Lines(List<Line> values) {
        this.values = List.copyOf(values);
    }

    public void draw(LadderCanvas canvas) {
        values.forEach(value -> value.draw(canvas));
    }
}
