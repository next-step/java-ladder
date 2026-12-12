package nextstep.ladder.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class GameResult {

    private final Map<Name, Prize> result;

    public GameResult(Participants participants, MatchingResult matchingResult, Prizes prizes) {
        this(zip(participants, matchingResult, prizes));
    }

    public GameResult(Map<Name, Prize> result) {
        this.result = Collections.unmodifiableMap(new LinkedHashMap<>(result));
    }

    private static Map<Name, Prize> zip(Participants participants, MatchingResult matchingResult, Prizes prizes) {
        validateCountMatch(participants, prizes);
        Map<Name, Prize> result = new LinkedHashMap<>();
        for (int value = 0; value < participants.count(); value++) {
            Position startPosition = new Position(value);
            result.put(participants.nameAt(startPosition),
                    prizes.prizeAt(matchingResult.endPositionOf(startPosition)));
        }
        return result;
    }

    private static void validateCountMatch(Participants participants, Prizes prizes) {
        if (participants.count() != prizes.count()) {
            throw new IllegalArgumentException("실행 결과 개수는 참여자 수와 같아야 합니다.");
        }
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