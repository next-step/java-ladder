package nextstep.ladder.engine.chain;

import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.engine.LadderGame;

import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

/** 방향 체인(Direction)으로 사다리를 들고 있는 엔진. */
public class ChainLadderGame implements LadderGame {

    private final Ladder ladder;
    private final Prizes prizes;

    public ChainLadderGame(String names, String prizes, int height, BooleanSupplier generator) {
        this.ladder = new Ladder(names, height, generator);
        this.prizes = new Prizes(prizes);
    }

    @Override
    public List<String> names() {
        return ladder.players().names().stream().map(Name::value).toList();
    }

    @Override
    public List<String> prizes() {
        return prizes.values().stream().map(Prize::value).toList();
    }

    @Override
    public boolean[][] rungs() {
        return ladder.lines().stream().map(ChainLadderGame::toRow).toArray(boolean[][]::new);
    }

    @Override
    public Map<String, String> play() {
        return ladder.play(prizes).pairs();
    }

    private static boolean[] toRow(Line line) {
        boolean[] row = new boolean[line.size() - 1];
        for (int column = 0; column < row.length; column++) {
            row[column] = line.hasRung(column);
        }
        return row;
    }
}
