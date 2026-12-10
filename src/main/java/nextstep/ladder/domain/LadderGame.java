package nextstep.ladder.domain;

import nextstep.ladder.engine.Height;
import nextstep.ladder.engine.LineLadder;
import nextstep.ladder.engine.LineStrategy;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LadderGame {

    private final Participants participants;
    private final LineLadder ladder;

    public LadderGame(String names, String prizes, int height, LineStrategy lineStrategy) {
        this(new Participants(names, prizes), new Height(height), lineStrategy);
    }

    public LadderGame(Participants participants, Height height, LineStrategy lineStrategy) {
        this(participants, new LineLadder(participants.size(), height, lineStrategy));
    }

    public LadderGame(Participants participants, LineLadder ladder) {
        validateWidth(participants, ladder);
        this.participants = participants;
        this.ladder = ladder;
    }

    private void validateWidth(Participants participants, LineLadder ladder) {
        if (participants.size() != ladder.width()) {
            throw new RuntimeException("참여자 수와 사다리 폭이 같아야 합니다.");
        }
    }

    public List<String> toNames() {
        return participants.toNames();
    }

    public List<String> toPrizes() {
        return participants.toPrizes();
    }

    public List<List<Boolean>> toBridges() {
        return ladder.toBridges();
    }

    public LadderResult play() {
        Map<Name, Prize> results = new LinkedHashMap<>();
        for (int start = 0; start < participants.size(); start++) {
            int end = ladder.move(start);
            results.put(participants.nameAt(start), participants.prizeAt(end));
        }
        return new LadderResult(results);
    }
}
