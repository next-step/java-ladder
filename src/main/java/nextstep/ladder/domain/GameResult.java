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

    /** 경계 밖으로 넘길 원시값 쌍. 입력 순서를 지킨다. */
    public Map<String, String> pairs() {
        Map<String, String> pairs = new LinkedHashMap<>();
        result.forEach((name, prize) -> pairs.put(name.value(), prize.value()));
        return pairs;
    }

    public Map<Name, Prize> all() {
        return result;
    }
}
