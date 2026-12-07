package nextstep.ladder.domain;

import nextstep.ladder.dto.LadderResult;

public class LadderGame {

    private final Names names;
    private final Ladder ladder;

    public LadderGame(Names names, Height height, LineStrategy lineStrategy) {
        this(names, new Ladder(names.size(), height, lineStrategy));
    }

    public LadderGame(Names names, Ladder ladder) {
        this.names = names;
        this.ladder = ladder;
    }

    public LadderResult result() {
        return new LadderResult(names.toStrings(), ladder.toPoints());
    }
}
