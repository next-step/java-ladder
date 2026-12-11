package nextstep.ladder.enginecore;

import java.util.List;
import java.util.Objects;

public class RowShape {

    private final List<Boolean> connections;

    public RowShape(Boolean... connections) {
        this(List.of(connections));
    }

    public RowShape(List<Boolean> connections) {
        RowRule.validateNoOverlap(connections.size(), connections::get);
        this.connections = List.copyOf(connections);
    }

    public List<Boolean> connections() {
        return connections;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        RowShape rowShape = (RowShape) other;
        return connections.equals(rowShape.connections);
    }

    @Override
    public int hashCode() {
        return Objects.hash(connections);
    }
}
