package nextstep.ladder.domain;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Names {

    private static final String DELIMITER = ",";
    private static final int KEEP_TRAILING_EMPTY = -1;
    private static final int MIN_COUNT = 2;

    private final List<Name> names;

    public Names(String names) {
        this(toNames(names));
    }

    public Names(List<Name> names) {
        validateCount(names);
        validateDuplicate(names);
        validateNotAll(names);
        this.names = List.copyOf(names);
    }

    private void validateCount(List<Name> names) {
        if (names.size() < MIN_COUNT) {
            throw new RuntimeException("참여자는 " + MIN_COUNT + "명 이상이어야 합니다.");
        }
    }

    private void validateDuplicate(List<Name> names) {
        if (new HashSet<>(names).size() != names.size()) {
            throw new RuntimeException("참여자 이름은 중복될 수 없습니다.");
        }
    }

    private void validateNotAll(List<Name> names) {
        boolean hasAll = names.stream()
                .anyMatch(Name::isAll);
        if (hasAll) {
            throw new RuntimeException("참여자 이름은 전체 조회 명령과 같을 수 없습니다.");
        }
    }

    private static List<Name> toNames(String names) {
        return Arrays.stream(names.split(DELIMITER, KEEP_TRAILING_EMPTY))
                .map(Name::new)
                .toList();
    }

    public int size() {
        return names.size();
    }

    public Name nameAt(int position) {
        return names.get(position);
    }

    public List<String> toStrings() {
        return names.stream()
                .map(Name::toString)
                .toList();
    }
}
