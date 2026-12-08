package nextstep.ladder.domain;

import nextstep.ladder.dto.PlayerResult;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LadderResult {

    private final Map<Name, Prize> results;

    public LadderResult(Map<Name, Prize> results) {
        this.results = Collections.unmodifiableMap(new LinkedHashMap<>(results));
    }

    public PlayerResult toPlayerResult(Name name) {
        validateParticipant(name);
        Prize prize = results.get(name);
        return new PlayerResult(name.toString(), prize.toString());
    }

    public List<PlayerResult> toPlayerResults() {
        return results.keySet()
                .stream()
                .map(this::toPlayerResult)
                .toList();
    }

    private void validateParticipant(Name name) {
        if (!results.containsKey(name)) {
            throw new RuntimeException(name + "은(는) 참여자가 아닙니다.");
        }
    }
}
