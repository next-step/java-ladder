package nextstep.ladder.engine.rungset;

import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.engine.LadderGame;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

/** 발판이 걸린 칸 번호 집합으로 사다리를 들고 있는 엔진. */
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
        List<RungRow> rows = ladder.rows();
        boolean[][] rungs = new boolean[rows.size()][];
        for (int row = 0; row < rows.size(); row++) {
            rungs[row] = toRow(rows.get(row));
        }
        return rungs;
    }

    @Override
    public Map<String, String> play() {
        GameResult result = ladder.play(prizes);
        Map<String, String> pairs = new LinkedHashMap<>();
        result.all().forEach((name, prize) -> pairs.put(name.value(), prize.value()));
        return pairs;
    }

    private static boolean[] toRow(RungRow row) {
        boolean[] rungs = new boolean[row.size() - 1];
        for (int column = 0; column < rungs.length; column++) {
            rungs[column] = row.hasRung(column);
        }
        return rungs;
    }
}
