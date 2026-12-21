package nextstep.ladder.domain;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GameResult {

    private final Map<Name, Prize> result;

    private GameResult(Map<Name, Prize> result) {
        this.result = Collections.unmodifiableMap(new LinkedHashMap<>(result));
    }

    public static GameResult of(Players players, Ladder ladder, Prizes prizes) {
        List<Name> names = players.names();
        if (names.size() != prizes.count()) {
            throw new IllegalArgumentException("참여자 수와 실행 결과 수가 다르다: " + prizes.count());
        }
        Map<Name, Prize> result = new LinkedHashMap<>();
        for (int start = 0; start < names.size(); start++) {
            result.put(names.get(start), prizes.prizeAt(ladder.ride(start)));
        }
        return new GameResult(result);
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
