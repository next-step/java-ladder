package nextstep.ladder.rungengine;

import java.util.List;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderResult;
import nextstep.ladder.enginecore.EngineResult;
import nextstep.ladder.enginecore.GameResult;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.LineGenerator;
import nextstep.ladder.enginecore.Name;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Prize;
import nextstep.ladder.enginecore.Prizes;

public class RungLadderEngine implements LadderEngine {

    private final LineGenerator lineGenerator;

    public RungLadderEngine(LineGenerator lineGenerator) {
        this.lineGenerator = lineGenerator;
    }

    @Override
    public LadderResult run(List<String> names, List<String> prizes, int height) {
        Participants participants = new Participants(names.stream().map(Name::new).toList());
        Prizes prizeList = new Prizes(prizes.stream().map(Prize::new).toList());
        validateCountMatch(participants, prizeList);
        RungLadder ladder = new RungLadder(new Height(height), participants.count(), lineGenerator);
        GameResult gameResult = new GameResult(participants, ladder.endPositions(), prizeList);
        return new EngineResult(participants, ladder.renderRows(), prizeList, gameResult);
    }

    private void validateCountMatch(Participants participants, Prizes prizes) {
        if (participants.count() != prizes.count()) {
            throw new IllegalArgumentException("실행 결과 개수는 참여자 수와 같아야 합니다.");
        }
    }
}
