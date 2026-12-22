package nextstep.ladder.grid;

import nextstep.ladder.engine.BridgeStrategy;
import nextstep.ladder.engine.LadderGame;

import java.util.List;

public class GridLadderGame implements LadderGame {

    private final Entries entries;
    private final GridLadder ladder;

    public GridLadderGame(List<String> names, List<String> prizes, int height, BridgeStrategy bridgeStrategy) {
        this(new Entries(names, prizes), height, bridgeStrategy);
    }

    public GridLadderGame(Entries entries, int height, BridgeStrategy bridgeStrategy) {
        this(entries, new GridLadder(entries.size(), height, bridgeStrategy));
    }

    public GridLadderGame(Entries entries, GridLadder ladder) {
        validateWidth(entries, ladder);
        this.entries = entries;
        this.ladder = ladder;
    }

    private void validateWidth(Entries entries, GridLadder ladder) {
        if (entries.size() != ladder.width()) {
            throw new RuntimeException("참여자 수와 사다리 폭이 같아야 합니다.");
        }
    }

    @Override
    public List<String> toNames() {
        return entries.toNames();
    }

    @Override
    public List<String> toPrizes() {
        return entries.toPrizes();
    }

    @Override
    public List<List<Boolean>> toBridges() {
        return ladder.toBridges();
    }

    @Override
    public GridLadderResult play() {
        return entries.match(ladder);
    }
}
