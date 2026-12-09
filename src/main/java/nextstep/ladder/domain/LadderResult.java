package nextstep.ladder.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class LadderResult {

    private final Map<Name, Prize> results;

    public LadderResult(Map<Name, Prize> results) {
        this.results = Collections.unmodifiableMap(new LinkedHashMap<>(results));
    }

    public Prize prizeOf(Name name) {
        validateParticipant(name);
        return results.get(name);
    }

    public Map<Name, Prize> toMap() {
        return results;
    }

    private void validateParticipant(Name name) {
        if (!results.containsKey(name)) {
            throw new RuntimeException(name + "은(는) 참여자가 아닙니다.");
        }
    }
}
