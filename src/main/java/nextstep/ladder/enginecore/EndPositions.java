package nextstep.ladder.enginecore;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

public class EndPositions {

    private final List<Position> positions;

    public EndPositions(Integer... positions) {
        this(Arrays.stream(positions).map(Position::new).toList());
    }

    public EndPositions(List<Position> positions) {
        validatePermutation(positions);
        this.positions = List.copyOf(positions);
    }

    private void validatePermutation(List<Position> positions) {
        boolean permutation = IntStream.range(0, positions.size())
                .allMatch(value -> positions.contains(new Position(value)));
        if (!permutation) {
            throw new IllegalArgumentException("도착 위치는 0부터 n-1까지의 순열이어야 합니다.");
        }
    }

    public Position positionAt(Position startPosition) {
        return positions.get(startPosition.value());
    }

    public int count() {
        return positions.size();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        EndPositions endPositions = (EndPositions) other;
        return positions.equals(endPositions.positions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(positions);
    }
}