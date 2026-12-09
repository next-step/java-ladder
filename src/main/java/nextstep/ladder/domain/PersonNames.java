package nextstep.ladder.domain;

import java.util.List;

public class PersonNames {

    private final List<PersonName> values;

    public PersonNames(List<PersonName> values) {
        this.values = List.copyOf(values);
    }
}
