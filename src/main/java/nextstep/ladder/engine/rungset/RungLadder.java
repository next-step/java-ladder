package nextstep.ladder.engine.rungset;

import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Players;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

public class RungLadder {

    private final Players players;
    private final RungRows rows;

    public RungLadder(String names, int height, BooleanSupplier generator) {
        this(new Players(names), new Height(height), generator);
    }

    public RungLadder(Players players, Height height, BooleanSupplier generator) {
        this.players = players;
        this.rows = new RungRows(players.count(), height, generator);
    }

    public GameResult play(Prizes prizes) {
        List<Name> names = players.names();
        if (names.size() != prizes.count()) {
            throw new IllegalArgumentException("참여자 수와 실행 결과 수가 다르다: " + prizes.count());
        }
        Map<Name, Prize> result = new LinkedHashMap<>();
        for (int start = 0; start < names.size(); start++) {
            result.put(names.get(start), prizes.prizeAt(rows.ride(start)));
        }
        return new GameResult(result);
    }

    public Players players() {
        return players;
    }

    public List<RungRow> rows() {
        return rows.values();
    }
}
