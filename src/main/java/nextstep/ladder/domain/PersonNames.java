package nextstep.ladder.domain;

import java.util.Arrays;
import java.util.List;

public class PersonNames {

    private static final String DELIMITER = ",";

    private final List<PersonName> values;

    public PersonNames(String values) {
        this(names(values));
    }

    public PersonNames(List<PersonName> values) {
        this.values = List.copyOf(values);
    }

    public Line line(RungStrategy strategy) {
        return new Line(values.size() - 1, strategy);
    }

    public void draw(LadderCanvas canvas) {
        values.forEach(value -> value.draw(canvas));
        canvas.endLine();
    }

    private static List<PersonName> names(String values) {
        return Arrays.stream(values.split(DELIMITER))
                .map(PersonName::new)
                .toList();
    }
}
