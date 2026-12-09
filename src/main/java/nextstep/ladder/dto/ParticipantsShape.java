package nextstep.ladder.dto;

import nextstep.ladder.domain.LadderGame;

import java.util.List;

public record ParticipantsShape(List<String> names, List<String> prizes) {

    public ParticipantsShape(LadderGame ladderGame) {
        this(ladderGame.toNames(), ladderGame.toPrizes());
    }
}
