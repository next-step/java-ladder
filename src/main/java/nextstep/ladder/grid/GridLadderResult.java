package nextstep.ladder.grid;

import nextstep.ladder.engine.LadderResult;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class GridLadderResult implements LadderResult {

    private final Map<String, String> results;

    public GridLadderResult(Map<String, String> results) {
        this.results = Collections.unmodifiableMap(new LinkedHashMap<>(results));
    }

    @Override
    public String prizeOf(String name) {
        validateParticipant(name);
        return results.get(name);
    }

    private void validateParticipant(String name) {
        if (!results.containsKey(name)) {
            throw new RuntimeException(name + "은(는) 참여자가 아닙니다.");
        }
    }

    @Override
    public Map<String, String> toStrings() {
        return results;
    }
}
