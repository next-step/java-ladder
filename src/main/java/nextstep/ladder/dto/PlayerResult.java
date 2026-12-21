package nextstep.ladder.dto;

import nextstep.ladder.line.Name;
import nextstep.ladder.line.Prize;

public record PlayerResult(String name, String prize) {

    public PlayerResult(Name name, Prize prize) {
        this(name.toString(), prize.toString());
    }
}
