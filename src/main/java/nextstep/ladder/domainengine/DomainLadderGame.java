package nextstep.ladder.domainengine;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Ladder;
import nextstep.ladder.domain.Line;
import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Participants;
import nextstep.ladder.domain.Position;
import nextstep.ladder.domain.Prize;
import nextstep.ladder.domain.Prizes;
import nextstep.ladder.engine.LadderGame;

public class DomainLadderGame implements LadderGame {

    private final Participants participants;
    private final Prizes prizes;
    private final Ladder ladder;
    private final GameResult gameResult;

    public DomainLadderGame(List<String> names, List<String> prizes, List<List<Boolean>> rows) {
        this(names, prizes, toLadder(rows));
    }

    public DomainLadderGame(List<String> names, List<String> prizes, Ladder ladder) {
        this.participants = toParticipants(names);
        this.prizes = toPrizes(prizes);
        this.ladder = ladder;
        this.gameResult = new GameResult(participants, ladder.play(), this.prizes);
    }

    private static Participants toParticipants(List<String> names) {
        return new Participants(names.stream().map(Name::new).toList());
    }

    private static Prizes toPrizes(List<String> prizes) {
        return new Prizes(prizes.stream().map(Prize::new).toList());
    }

    private static Ladder toLadder(List<List<Boolean>> rows) {
        return new Ladder(rows.stream().map(Line::new).toList());
    }

    @Override
    public List<String> names() {
        return participants.names().stream()
                .map(Name::value)
                .toList();
    }

    @Override
    public List<String> prizes() {
        return IntStream.range(0, prizes.count())
                .mapToObj(Position::new)
                .map(prizes::prizeAt)
                .map(Prize::value)
                .toList();
    }

    @Override
    public List<List<Boolean>> rows() {
        return ladder.lines().stream()
                .map(Line::points)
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
        return Collections.unmodifiableMap(results);
    }
}