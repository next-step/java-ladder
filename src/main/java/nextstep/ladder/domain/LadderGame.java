package nextstep.ladder.domain;

import java.util.LinkedHashMap;
import java.util.Map;

public class LadderGame {

    private final Participants participants;
    private final Ladder ladder;
    private final Prizes prizes;

    public LadderGame(Participants participants, Ladder ladder, Prizes prizes) {
        validateCountMatch(participants, prizes);
        this.participants = participants;
        this.ladder = ladder;
        this.prizes = prizes;
    }

    private void validateCountMatch(Participants participants, Prizes prizes) {
        if (participants.count() != prizes.count()) {
            throw new IllegalArgumentException("실행 결과 개수는 참여자 수와 같아야 합니다.");
        }
    }

    public GameResult play() {
        Map<Name, Prize> result = new LinkedHashMap<>();
        for (int position = 0; position < participants.count(); position++) {
            result.put(participants.nameAt(position), prizes.prizeAt(ladder.climb(position)));
        }
        return new GameResult(result);
    }
}