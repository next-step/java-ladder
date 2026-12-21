package nextstep.ladder.dto;

import nextstep.ladder.line.LineLadderGame;

import java.util.List;

public record ParticipantsShape(List<String> names, List<String> prizes) {

    public ParticipantsShape(LineLadderGame ladderGame) {
        this(ladderGame.toNames(), ladderGame.toPrizes());
    }
}
