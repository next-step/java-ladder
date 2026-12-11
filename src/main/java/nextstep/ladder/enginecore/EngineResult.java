package nextstep.ladder.enginecore;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import nextstep.ladder.engine.LadderResult;

public class EngineResult implements LadderResult {

    private final Participants participants;
    private final LadderShape ladderShape;
    private final Prizes prizes;
    private final GameResult gameResult;

    public EngineResult(Participants participants, LadderShape ladderShape, Prizes prizes, GameResult gameResult) {
        this.participants = participants;
        this.ladderShape = ladderShape;
        this.prizes = prizes;
        this.gameResult = gameResult;
    }

    @Override
    public List<String> participantNames() {
        return participants.names().stream()
                .map(Name::value)
                .toList();
    }

    @Override
    public List<List<Boolean>> lines() {
        return ladderShape.rows().stream()
                .map(RowShape::connections)
                .toList();
    }

    @Override
    public List<String> prizeNames() {
        return IntStream.range(0, prizes.count())
                .mapToObj(Position::new)
                .map(prizes::prizeAt)
                .map(Prize::value)
                .toList();
    }

    @Override
    public String prizeOf(String name) {
        return gameResult.prizeOf(new Name(name)).value();
    }

    @Override
    public Map<String, String> allResults() {
        Map<String, String> results = new LinkedHashMap<>();
        gameResult.all().forEach((name, prize) -> results.put(name.value(), prize.value()));
        return results;
    }
}
