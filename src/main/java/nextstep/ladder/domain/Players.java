package nextstep.ladder.domain;

import java.util.Arrays;
import java.util.List;

public class Players {

    private static final String DELIMITER = ",";
    private static final int MIN_COUNT = 2;

    private final List<Name> names;

    public Players(String names) {
        this.names = toNames(names);
        if (this.names.size() < MIN_COUNT) {
            throw new IllegalArgumentException("사다리는 " + MIN_COUNT + "명 이상이 참여해야 한다: " + names);
        }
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
