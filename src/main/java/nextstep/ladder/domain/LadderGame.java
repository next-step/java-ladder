package nextstep.ladder.domain;

import nextstep.ladder.dto.LadderShape;
import nextstep.ladder.dto.LineShape;

import java.util.List;

public class LadderGame {

    private final Names names;
    private final Ladder ladder;

    public LadderGame(String names, int height, LineStrategy lineStrategy) {
        this(new Names(names), new Height(height), lineStrategy);
    }

    public LadderGame(Names names, Height height, LineStrategy lineStrategy) {
        this(names, new Ladder(names.size(), height, lineStrategy));
    }

    public LadderGame(Names names, Ladder ladder) {
        validateWidth(names, ladder);
        this.names = names;
        this.ladder = ladder;
    }

    private void validateWidth(Names names, Ladder ladder) {
        if (names.size() != ladder.width()) {
            throw new RuntimeException("참여자 수와 사다리 폭이 같아야 합니다.");
        }
    }

    public LadderShape shape() {
        return new LadderShape(names.toStrings(), toLineShapes());
    }

    private List<LineShape> toLineShapes() {
        return ladder.toBridges()
                .stream()
                .map(LineShape::new)
                .toList();
    }
}
