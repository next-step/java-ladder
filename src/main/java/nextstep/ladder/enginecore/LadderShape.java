package nextstep.ladder.enginecore;

import java.util.List;
import java.util.Objects;

public class LadderShape {

    private final List<RowShape> rows;

    public LadderShape(RowShape... rows) {
        this(List.of(rows));
    }

    public LadderShape(List<RowShape> rows) {
        this.rows = List.copyOf(rows);
    }

    public List<RowShape> rows() {
        return rows;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        LadderShape ladderShape = (LadderShape) other;
        return rows.equals(ladderShape.rows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows);
    }
}
