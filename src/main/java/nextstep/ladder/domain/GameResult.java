package nextstep.ladder.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class GameResult {

    private final Map<Name, Prize> result;

    public GameResult(Map<Name, Prize> result) {
        this.result = Collections.unmodifiableMap(new LinkedHashMap<>(result));
    }

    public Prize find(Name name) {
        Prize prize = result.get(name);
        if (prize == null) {
            throw new IllegalArgumentException("참여하지 않은 이름이다: " + name.value());
        }
        return prize;
    }

    public Map<Name, Prize> all() {
        return result;
    }
}
