package nextstep.ladder.line;

import nextstep.ladder.engine.BridgeStrategy;
import nextstep.ladder.engine.LadderGame;

import java.util.List;

public class LineLadderGame implements LadderGame {

    private final Participants participants;
    private final LineLadder ladder;

    public LineLadderGame(List<String> names, List<String> prizes, int height, BridgeStrategy bridgeStrategy) {
        this(new Participants(names, prizes), new Height(height), bridgeStrategy);
    }

    public LineLadderGame(Participants participants, Height height, BridgeStrategy bridgeStrategy) {
        this(participants, new LineLadder(participants.size(), height, bridgeStrategy));
    }

    public LineLadderGame(Participants participants, LineLadder ladder) {
        validateWidth(participants, ladder);
        this.participants = participants;
        this.ladder = ladder;
    }

    private void validateWidth(Participants participants, LineLadder ladder) {
        if (participants.size() != ladder.width()) {
            throw new RuntimeException("참여자 수와 사다리 폭이 같아야 합니다.");
        }
    }

    @Override
    public List<String> toNames() {
        return participants.toNames();
    }

    @Override
    public List<String> toPrizes() {
        return participants.toPrizes();
    }

    @Override
    public List<List<Boolean>> toBridges() {
        return ladder.toBridges();
    }

    @Override
    public LineLadderResult play() {
        return participants.match(ladder);
    }
}
