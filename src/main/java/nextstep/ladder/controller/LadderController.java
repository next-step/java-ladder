package nextstep.ladder.controller;

import nextstep.ladder.domain.Height;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.LineGenerator;
import nextstep.ladder.domain.Participants;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

public class LadderController {

    private final InputView inputView;
    private final ResultView resultView;
    private final LineGenerator lineGenerator;

    public LadderController(InputView inputView, ResultView resultView, LineGenerator lineGenerator) {
        this.inputView = inputView;
        this.resultView = resultView;
        this.lineGenerator = lineGenerator;
    }

    public void run() {
        Participants participants = Participants.from(inputView.readParticipantNames());
        Height height = new Height(inputView.readMaximumHeight());
        Ladder ladder = Ladder.of(height, participants.count(), lineGenerator);
        resultView.printLadder(participants, ladder);
    }
}