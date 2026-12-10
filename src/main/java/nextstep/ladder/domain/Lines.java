package nextstep.ladder.domain;

import java.util.List;

public class Lines {

    private final List<Line> values;

    public Lines(List<Line> values) {
        this.values = List.copyOf(values);
    }
}
