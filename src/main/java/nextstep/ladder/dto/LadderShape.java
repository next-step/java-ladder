package nextstep.ladder.dto;

import nextstep.ladder.domain.LadderGame;

import java.util.List;

public record LadderShape(ParticipantsShape participants, List<LineShape> lines) {

    public LadderShape(LadderGame ladderGame) {
        this(new ParticipantsShape(ladderGame), toLineShapes(ladderGame.toBridges()));
    }

    private static List<LineShape> toLineShapes(List<List<Boolean>> bridges) {
        return bridges.stream()
                .map(LineShape::new)
                .toList();
    }
}
