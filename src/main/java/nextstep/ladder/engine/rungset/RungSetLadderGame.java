package nextstep.ladder.engine.rungset;

import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.engine.LadderGame;

import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

public class RungSetLadderGame implements LadderGame {

    private final RungLadder ladder;
    private final Prizes prizes;

    public RungSetLadderGame(String names, String prizes, int height, BooleanSupplier generator) {
        this.ladder = new RungLadder(names, height, generator);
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
        int columns = ladder.players().count() - 1;
        return ladder.rows().stream().map(row -> toRow(row, columns)).toArray(boolean[][]::new);
    }

    @Override
    public Map<String, String> play() {
        return ladder.play(prizes).pairs();
    }

    private static boolean[] toRow(RungRow row, int columns) {
        boolean[] rungs = new boolean[columns];
        for (int column = 0; column < rungs.length; column++) {
            rungs[column] = row.hasRung(column);
        }
        return rungs;
    }
}
