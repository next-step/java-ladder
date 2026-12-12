package nextstep.ladder.domain;

import java.util.Arrays;
import java.util.List;

public class Players {

    private static final String DELIMITER = ",";

    private final List<Name> names;

    public Players(String names) {
        this.names = toNames(names);
    }

    public int count() {
        return names.size();
    }

    public List<String> names() {
        return names.stream()
                .map(Name::value)
                .toList();
    }

    private static List<Name> toNames(String names) {
        return Arrays.stream(names.split(DELIMITER))
                .map(Name::new)
                .toList();
    }
}
