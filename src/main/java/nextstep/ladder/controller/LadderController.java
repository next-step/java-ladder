package nextstep.ladder.controller;

import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.LineGenerator;
import nextstep.ladder.domain.Participants;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

public class LadderController {

    private final LineGenerator lineGenerator;

    public LadderController(LineGenerator lineGenerator) {
        this.lineGenerator = lineGenerator;
    }

    public void run() {
        Participants participants = Participants.from(InputView.readParticipantNames());
        Height height = new Height(InputView.readMaximumHeight());
        Ladder ladder = Ladder.of(height, participants.count(), lineGenerator);
        ResultView.printLadder(participants, ladder);
    }
}