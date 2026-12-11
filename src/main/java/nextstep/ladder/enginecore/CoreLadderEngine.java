package nextstep.ladder.enginecore;

import java.util.List;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderResult;

public class CoreLadderEngine implements LadderEngine {

    private final LadderBuilder ladderBuilder;

    public CoreLadderEngine(LadderBuilder ladderBuilder) {
        this.ladderBuilder = ladderBuilder;
    }

    @Override
    public LadderResult run(List<String> names, List<String> prizes, int height) {
        Participants participants = new Participants(names.stream().map(Name::new).toList());
        Prizes prizeList = new Prizes(prizes.stream().map(Prize::new).toList());
        validateCountMatch(participants, prizeList);
        Ladder ladder = ladderBuilder.build(new Height(height), participants);
        GameResult gameResult = new GameResult(participants, ladder.endPositions(), prizeList);
        return new EngineResult(participants, ladder.render(), prizeList, gameResult);
    }

    private void validateCountMatch(Participants participants, Prizes prizes) {
        if (participants.count() != prizes.count()) {
            throw new IllegalArgumentException("실행 결과 개수는 참여자 수와 같아야 합니다.");
        }
    }
}
