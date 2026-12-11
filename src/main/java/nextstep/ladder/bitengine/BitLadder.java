package nextstep.ladder.bitengine;

import java.util.List;

public class BitLadder {

    private final List<RungRow> rows;

    public BitLadder(List<RungRow> rows) {
        validateSameGapCount(rows);
        this.rows = List.copyOf(rows);
    }

    private static void validateSameGapCount(List<RungRow> rows) {
        boolean mismatched = rows.stream()
                .anyMatch(row -> row.gapCount() != rows.get(0).gapCount());
        if (mismatched) {
            throw new IllegalArgumentException("사다리의 모든 행은 가로대 개수가 같아야 합니다.");
        }
    }

    public int climb(int start) {
        int position = start;
        for (RungRow row : rows) {
            position = row.move(position);
        }
        return position;
    }

    public boolean fits(int width) {
        return rows.stream()
                .allMatch(row -> row.gapCount() == width - 1);
    }

    public List<List<Boolean>> rows() {
        return rows.stream()
                .map(RungRow::points)
                .toList();
    }
}