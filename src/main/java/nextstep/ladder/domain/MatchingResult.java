package nextstep.ladder.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.IntStream;

public class MatchingResult {

    private final Map<Position, Position> result;

    public MatchingResult(Integer... endPositions) {
        this(toResult(endPositions));
    }

    public MatchingResult(Map<Position, Position> result) {
        validatePermutation(result);
        this.result = Collections.unmodifiableMap(new LinkedHashMap<>(result));
    }

    private static Map<Position, Position> toResult(Integer[] endPositions) {
        Map<Position, Position> result = new LinkedHashMap<>();
        for (int start = 0; start < endPositions.length; start++) {
            result.put(new Position(start), new Position(endPositions[start]));
        }
        return result;
    }

    private void validatePermutation(Map<Position, Position> result) {
        boolean permutation = IntStream.range(0, result.size())
                .mapToObj(Position::new)
                .allMatch(result::containsValue);
        if (!permutation) {
            throw new IllegalArgumentException("도착 위치는 0부터 n-1까지의 순열이어야 합니다.");
        }
    }

    public Position endPositionOf(Position startPosition) {
        Position endPosition = result.get(startPosition);
        if (endPosition == null) {
            throw new IllegalArgumentException("존재하지 않는 시작 위치입니다: " + startPosition.value());
        }
        return endPosition;
    }

    public int count() {
        return result.size();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        MatchingResult matchingResult = (MatchingResult) other;
        return result.equals(matchingResult.result);
    }

    @Override
    public int hashCode() {
        return Objects.hash(result);
    }
}