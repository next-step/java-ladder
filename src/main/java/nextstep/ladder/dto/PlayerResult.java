package nextstep.ladder.dto;

import nextstep.ladder.domain.Name;
import nextstep.ladder.domain.Prize;

public record PlayerResult(String name, String prize) {

    public PlayerResult(Name name, Prize prize) {
        this(name.toString(), prize.toString());
    }
}
