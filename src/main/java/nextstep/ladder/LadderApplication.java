package nextstep.ladder;

import nextstep.ladder.domain.LadderGame;
import nextstep.ladder.domain.LadderResult;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Names;
import nextstep.ladder.domain.Participants;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.dto.LadderShape;
import nextstep.ladder.dto.PlayerResult;
import nextstep.ladder.engine.ArrivalLadder;
import nextstep.ladder.engine.Height;
import nextstep.ladder.engine.LadderFactory;
import nextstep.ladder.engine.LineLadder;
import nextstep.ladder.engine.RandomLineStrategy;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

import java.util.List;

public class LadderApplication {

    public static void main(String[] args) {
        Participants participants = readParticipants(readNames());
        Height height = readHeight();
        LadderFactory ladderFactory = width -> new ArrivalLadder(new LineLadder(width, height, new RandomLineStrategy()));
        LadderGame ladderGame = new LadderGame(participants, ladderFactory);
        ResultView.viewLadder(new LadderShape(ladderGame));
        viewResults(ladderGame.play());
    }

    private static void viewResults(LadderResult ladderResult) {
        Name name = readPlayerName();
        while (!name.isAll()) {
            viewPlayerResult(ladderResult, name);
            name = readPlayerName();
        }
        ResultView.viewResults(toPlayerResults(ladderResult));
    }

    private static List<PlayerResult> toPlayerResults(LadderResult ladderResult) {
        return ladderResult.toStrings()
                .entrySet()
                .stream()
                .map(entry -> new PlayerResult(entry.getKey(), entry.getValue()))
                .toList();
    }

    private static void viewPlayerResult(LadderResult ladderResult, Name name) {
        try {
            ResultView.viewResult(new PlayerResult(name, ladderResult.prizeOf(name)));
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
        }
    }

    private static Name readPlayerName() {
        try {
            return new Name(InputView.readPlayerName());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readPlayerName();
        }
    }

    private static Names readNames() {
        try {
            return new Names(InputView.readNames());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readNames();
        }
    }

    private static Participants readParticipants(Names names) {
        try {
            return new Participants(names, new Prizes(InputView.readPrizes()));
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readParticipants(names);
        }
    }

    private static Height readHeight() {
        try {
            return new Height(InputView.readHeight());
        } catch (RuntimeException exception) {
            ResultView.viewError(exception.getMessage());
            return readHeight();
        }
    }
}
