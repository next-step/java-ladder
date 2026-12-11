package nextstep.ladder.enginecore;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class GameResult {

    private final Map<Name, Prize> result;

    public GameResult(Participants participants, EndPositions endPositions, Prizes prizes) {
        this(zip(participants, endPositions, prizes));
    }

    public GameResult(Map<Name, Prize> result) {
        this.result = Collections.unmodifiableMap(new LinkedHashMap<>(result));
    }

    private static Map<Name, Prize> zip(Participants participants, EndPositions endPositions, Prizes prizes) {
        Map<Name, Prize> result = new LinkedHashMap<>();
        for (int value = 0; value < participants.count(); value++) {
            Position startPosition = new Position(value);
            result.put(participants.nameAt(startPosition),
                    prizes.prizeAt(endPositions.positionAt(startPosition)));
        }
        return result;
    }

    public Prize prizeOf(Name name) {
        Prize prize = result.get(name);
        if (prize == null) {
            throw new IllegalArgumentException("존재하지 않는 참여자입니다: " + name.value());
        }
        return prize;
    }

    public Map<Name, Prize> all() {
        return result;
    }
}