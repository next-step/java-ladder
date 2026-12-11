package nextstep.ladder.lineengine;

import java.util.List;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderResult;
import nextstep.ladder.enginecore.EngineResult;
import nextstep.ladder.enginecore.Height;
import nextstep.ladder.enginecore.Name;
import nextstep.ladder.enginecore.Participants;
import nextstep.ladder.enginecore.Prize;
import nextstep.ladder.enginecore.Prizes;

public class LineLadderEngine implements LadderEngine {

    private final LineGenerator lineGenerator;

    public LineLadderEngine(LineGenerator lineGenerator) {
        this.lineGenerator = lineGenerator;
    }

    @Override
    public LadderResult run(List<String> names, List<String> prizes, int height) {
        Participants participants = new Participants(names.stream().map(Name::new).toList());
        Prizes prizeList = new Prizes(prizes.stream().map(Prize::new).toList());
        Ladder ladder = new Ladder(new Height(height), participants, lineGenerator);
        LadderGame ladderGame = new LadderGame(participants, ladder, prizeList);
        return new EngineResult(participants, renderLines(ladder), prizeList, ladderGame.play());
    }

    private List<List<Boolean>> renderLines(Ladder ladder) {
        return ladder.lines().stream()
                .map(this::renderLine)
                .toList();
    }

    private List<Boolean> renderLine(Line line) {
        return line.points().stream()
                .map(Point::isConnected)
                .toList();
    }
}