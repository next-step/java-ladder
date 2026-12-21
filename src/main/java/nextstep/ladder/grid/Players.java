package nextstep.ladder.grid;

import java.util.Arrays;
import java.util.List;

public class Players {

    private static final String DELIMITER = ",";
    private static final int KEEP_TRAILING_EMPTY = -1;
    private static final int MIN_COUNT = 2;
    private static final int MAX_LENGTH = 5;
    private static final String ALL = "all";
    private static final int NOT_FOUND = -1;

    private final List<String> names;

    public Players(String names) {
        this(split(names));
    }

    public Players(List<String> names) {
        validateCount(names);
        names.forEach(Players::validateLength);
        names.forEach(Players::validateNotAll);
        validateNotDuplicated(names);
        this.names = List.copyOf(names);
    }

    private void validateCount(List<String> names) {
        if (names.size() < MIN_COUNT) {
            throw new RuntimeException("참여자는 " + MIN_COUNT + "명 이상이어야 합니다.");
        }
    }

    private static void validateLength(String name) {
        if (name.isBlank() || name.length() > MAX_LENGTH) {
            throw new RuntimeException("이름은 1~" + MAX_LENGTH + "글자여야 합니다.");
        }
    }

    private static void validateNotAll(String name) {
        if (ALL.equals(name)) {
            throw new RuntimeException("이름으로 " + ALL + "은(는) 쓸 수 없습니다.");
        }
    }

    private void validateNotDuplicated(List<String> names) {
        long distinctCount = names.stream()
                .distinct()
                .count();
        if (distinctCount != names.size()) {
            throw new RuntimeException("같은 이름이 있습니다.");
        }
    }

    private static List<String> split(String names) {
        return Arrays.stream(names.split(DELIMITER, KEEP_TRAILING_EMPTY))
                .map(String::trim)
                .toList();
    }

    public int indexOf(String name) {
        int index = names.indexOf(name);
        if (index == NOT_FOUND) {
            throw new RuntimeException(name + "은(는) 참여자가 아닙니다.");
        }
        return index;
    }

    public int size() {
        return names.size();
    }

    public List<String> toStrings() {
        return names;
    }
}
