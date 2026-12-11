package nextstep.ladder.enginecore;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Participants {

    private static final String NAME_DELIMITER = ",";
    private static final int MINIMUM_COUNT = 2;

    private final List<Name> names;

    public Participants(String commaSeparatedNames) {
        this(Arrays.stream(commaSeparatedNames.split(NAME_DELIMITER))
                .map(Name::new)
                .toList());
    }

    public Participants(Name... names) {
        this(List.of(names));
    }

    public Participants(List<Name> names) {
        validateMinimumCount(names);
        this.names = List.copyOf(names);
    }

    private void validateMinimumCount(List<Name> names) {
        if (names.size() < MINIMUM_COUNT) {
            throw new IllegalArgumentException("참여자는 최소 " + MINIMUM_COUNT + "명 이상이어야 합니다.");
        }
    }

    public int count() {
        return names.size();
    }

    public Name nameAt(Position position) {
        return names.get(position.value());
    }

    public List<Name> names() {
        return names;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Participants participants = (Participants) other;
        return names.equals(participants.names);
    }

    @Override
    public int hashCode() {
        return Objects.hash(names);
    }
}