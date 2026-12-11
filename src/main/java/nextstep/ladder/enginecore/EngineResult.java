package nextstep.ladder.enginecore;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import nextstep.ladder.engine.LadderResult;

public class EngineResult implements LadderResult {

    private final Participants participants;
    private final List<List<Boolean>> lines;
    private final Prizes prizes;
    private final GameResult gameResult;

    public EngineResult(Participants participants, List<List<Boolean>> lines, Prizes prizes, GameResult gameResult) {
        this.participants = participants;
        this.lines = List.copyOf(lines);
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
        return lines;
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
