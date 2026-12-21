package nextstep.ladder.grid;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class GridLadderResult {

    private final Map<String, String> results;

    public GridLadderResult(Map<String, String> results) {
        this.results = Collections.unmodifiableMap(new LinkedHashMap<>(results));
    }

    public Map<String, String> toStrings() {
        return results;
    }
}
