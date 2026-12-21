package nextstep.ladder;

import nextstep.ladder.line.LineLadderGame;
import nextstep.ladder.line.LineLadderResult;
import nextstep.ladder.line.Name;
import nextstep.ladder.line.Names;
import nextstep.ladder.line.Participants;
import nextstep.ladder.line.Prizes;
import nextstep.ladder.dto.LadderShape;
import nextstep.ladder.dto.PlayerResult;
import nextstep.ladder.line.Height;
import nextstep.ladder.factory.RandomBridgeStrategy;
import nextstep.ladder.view.InputView;
import nextstep.ladder.view.ResultView;

import java.util.List;

public class LadderApplication {

    public static void main(String[] args) {
        Participants participants = readParticipants(readNames());
        Height height = readHeight();
        LineLadderGame ladderGame = new LineLadderGame(participants, height, new RandomBridgeStrategy());
        ResultView.viewLadder(new LadderShape(ladderGame));
        viewResults(ladderGame.play());
    }

    private static void viewResults(LineLadderResult ladderResult) {
        Name name = readPlayerName();
        while (!name.isAll()) {
            viewPlayerResult(ladderResult, name);
            name = readPlayerName();
        }
        ResultView.viewResults(toPlayerResults(ladderResult));
    }

    private static List<PlayerResult> toPlayerResults(LineLadderResult ladderResult) {
        return ladderResult.toStrings()
                .entrySet()
                .stream()
                .map(entry -> new PlayerResult(entry.getKey(), entry.getValue()))
                .toList();
    }

    private static void viewPlayerResult(LineLadderResult ladderResult, Name name) {
        try {
            ResultView.viewResult(new PlayerResult(name.toString(), ladderResult.prizeOf(name.toString())));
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
