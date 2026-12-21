package nextstep.ladder.line;

import nextstep.ladder.engine.LadderResult;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class LineLadderResult implements LadderResult {

    private final Map<Name, Prize> results;

    public LineLadderResult(Map<Name, Prize> results) {
        this.results = Collections.unmodifiableMap(new LinkedHashMap<>(results));
    }

    @Override
    public String prizeOf(String name) {
        return prizeOf(new Name(name)).toString();
    }

    private Prize prizeOf(Name name) {
        validateParticipant(name);
        return results.get(name);
    }

    @Override
    public Map<String, String> toStrings() {
        Map<String, String> strings = new LinkedHashMap<>();
        for (Map.Entry<Name, Prize> result : results.entrySet()) {
            strings.put(result.getKey().toString(), result.getValue().toString());
        }
        return strings;
    }

    private void validateParticipant(Name name) {
        if (!results.containsKey(name)) {
            throw new RuntimeException(name + "은(는) 참여자가 아닙니다.");
        }
    }
}
