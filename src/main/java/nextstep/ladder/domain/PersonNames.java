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

    private static List<PersonName> names(String values) {
        return Arrays.stream(values.split(DELIMITER))
                .map(PersonName::new)
                .toList();
    }
}
