package nextstep.ladder.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class GameResult {

    private final Map<Name, Prize> result;

    public GameResult(Map<Name, Prize> result) {
        this.result = Collections.unmodifiableMap(new LinkedHashMap<>(result));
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