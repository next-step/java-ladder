package nextstep.ladder.lineengine;

import nextstep.ladder.enginecore.GameResult;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Prizes;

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
        return new GameResult(participants, ladder.endPositions(participants.count()), prizes);
    }
}