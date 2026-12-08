package nextstep.ladder.domain;

import java.util.Objects;

public class Name {

    private static final int MAX_LENGTH = 5;
    private static final String ALL = "all";

    private final String name;

    public Name(String name) {
        validateBlank(name);
        String strippedName = name.strip();
        validateLength(strippedName);
        this.name = strippedName;
    }

    private void validateBlank(String name) {
        if (name == null || name.isBlank()) {
            throw new RuntimeException("이름은 비어 있을 수 없습니다.");
        }
    }

    private void validateLength(String name) {
        if (name.length() > MAX_LENGTH) {
            throw new RuntimeException("이름은 " + MAX_LENGTH + "글자를 넘을 수 없습니다.");
        }
    }

    public boolean isAll() {
        return ALL.equals(name);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Name otherName)) {
            return false;
        }
        return name.equals(otherName.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
