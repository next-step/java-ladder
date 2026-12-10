package nextstep.ladder.domain;

import java.util.List;

public class Line {

    private final List<Rung> values;

    public Line(List<Rung> values) {
        this.values = List.copyOf(values);
    }
}
