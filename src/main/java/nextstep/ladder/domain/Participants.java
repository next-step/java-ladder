package nextstep.ladder.domain;

import java.util.List;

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

    public Name nameAt(int position) {
        return names.nameAt(position);
    }

    public Prize prizeAt(int position) {
        return prizes.prizeAt(position);
    }

    public List<String> toNameStrings() {
        return names.toStrings();
    }

    public List<String> toPrizeStrings() {
        return prizes.toStrings();
    }
}
