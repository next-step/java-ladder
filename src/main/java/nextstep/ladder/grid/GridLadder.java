package nextstep.ladder.grid;

import nextstep.ladder.engine.BridgeStrategy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class GridLadder {

    private static final int MIN_HEIGHT = 1;
    private static final int MIN_WIDTH = 2;
    private static final int FIRST_POSITION = 0;

    private final boolean[][] bridges;

    public GridLadder(int width, int height, BridgeStrategy bridgeStrategy) {
        this(createBridges(width - 1, height, bridgeStrategy));
    }

    public GridLadder(boolean[][] bridges) {
        validateHeight(bridges);
        validateWidth(bridges);
        validateSameColumns(bridges);
        validateNotAdjacent(bridges);
        this.bridges = copy(bridges);
    }

    private void validateHeight(boolean[][] bridges) {
        if (bridges.length < MIN_HEIGHT) {
            throw new RuntimeException("사다리 높이는 " + MIN_HEIGHT + " 이상이어야 합니다.");
        }
    }

    private void validateWidth(boolean[][] bridges) {
        if (toWidth(bridges[0]) < MIN_WIDTH) {
            throw new RuntimeException("사다리 폭(기둥 수)은 " + MIN_WIDTH + " 이상이어야 합니다.");
        }
    }

    private void validateSameColumns(boolean[][] bridges) {
        for (boolean[] row : bridges) {
            validateColumns(row, bridges[0].length);
        }
    }

    private void validateColumns(boolean[] row, int columns) {
        if (row.length != columns) {
            throw new RuntimeException("사다리의 모든 행은 칸 수가 같아야 합니다.");
        }
    }

    private void validateNotAdjacent(boolean[][] bridges) {
        for (boolean[] row : bridges) {
            validateNotAdjacent(row);
        }
    }

    private void validateNotAdjacent(boolean[] row) {
        for (int column = 1; column < row.length; column++) {
            validateNotBothDrawn(row[column - 1], row[column]);
        }
    }

    private void validateNotBothDrawn(boolean left, boolean right) {
        if (left && right) {
            throw new RuntimeException("이웃한 칸에 가로 라인을 연달아 놓을 수 없습니다.");
        }
    }

    private static boolean[][] copy(boolean[][] bridges) {
        boolean[][] copied = new boolean[bridges.length][];
        for (int row = 0; row < bridges.length; row++) {
            copied[row] = bridges[row].clone();
        }
        return copied;
    }

    private static boolean[][] createBridges(int columns, int height, BridgeStrategy bridgeStrategy) {
        boolean[][] bridges = new boolean[height][];
        for (int row = 0; row < height; row++) {
            bridges[row] = createRow(columns, bridgeStrategy);
        }
        return bridges;
    }

    private static boolean[] createRow(int columns, BridgeStrategy bridgeStrategy) {
        boolean[] row = new boolean[columns];
        for (int column = 0; column < columns; column++) {
            row[column] = canDraw(row, column, bridgeStrategy);
        }
        return row;
    }

    private static boolean canDraw(boolean[] row, int column, BridgeStrategy bridgeStrategy) {
        if (column > 0 && row[column - 1]) {
            return false;
        }
        return bridgeStrategy.canDraw();
    }

    public int width() {
        return toWidth(bridges[0]);
    }

    private static int toWidth(boolean[] row) {
        return row.length + 1;
    }

    public int move(int start) {
        validatePosition(start);
        int position = start;
        for (boolean[] row : bridges) {
            position = moveInRow(row, position);
        }
        return position;
    }

    private void validatePosition(int position) {
        if (position < FIRST_POSITION || position >= width()) {
            throw new RuntimeException("위치는 " + FIRST_POSITION + " 이상 " + width() + " 미만이어야 합니다.");
        }
    }

    private static int moveInRow(boolean[] row, int position) {
        if (position > FIRST_POSITION && row[position - 1]) {
            return position - 1;
        }
        if (position < row.length && row[position]) {
            return position + 1;
        }
        return position;
    }

    public List<List<Boolean>> toBridges() {
        return Arrays.stream(bridges)
                .map(GridLadder::toList)
                .toList();
    }

    private static List<Boolean> toList(boolean[] row) {
        return IntStream.range(0, row.length)
                .mapToObj(column -> row[column])
                .toList();
    }
}
