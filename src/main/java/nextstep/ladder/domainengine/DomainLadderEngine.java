package nextstep.ladder.domainengine;

import java.util.List;
import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.RandomLineGenerator;
import nextstep.ladder.engine.LadderEngine;
import nextstep.ladder.engine.LadderGame;

public class DomainLadderEngine implements LadderEngine {

    @Override
    public LadderGame create(List<String> names, List<String> prizes, int height) {
        Ladder ladder = new Ladder(new Height(height), names.size(), new RandomLineGenerator());
        return new DomainLadderGame(names, prizes, ladder);
    }
}