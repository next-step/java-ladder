package nextstep.ladder.domain;

import nextstep.ladder.engine.Ladder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Participants {

    private final Names names;
    private final Prizes prizes;

    public Participants(String names, String prizes) {
        this(new Names(names), new Prizes(prizes));
    }

    public Participants(Names names, Prizes prizes) {
        validateSameCount(names, prizes);
        this.names = names;
        this.prizes = prizes;
    }

    private void validateSameCount(Names names, Prizes prizes) {
        if (names.size() != prizes.size()) {
            throw new RuntimeException("참여자 수와 실행 결과 수가 같아야 합니다.");
        }
    }

    public int size() {
        return names.size();
    }

    public LadderResult match(Ladder ladder) {
        Map<Name, Prize> results = new LinkedHashMap<>();
        for (int start = 0; start < size(); start++) {
            int end = ladder.move(start);
            results.put(names.nameAt(start), prizes.prizeAt(end));
        }
        return new LadderResult(results);
    }

    public List<String> toNames() {
        return names.toStrings();
    }

    public List<String> toPrizes() {
        return prizes.toStrings();
    }
}
