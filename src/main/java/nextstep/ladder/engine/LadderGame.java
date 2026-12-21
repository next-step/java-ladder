package nextstep.ladder.engine;

import java.util.List;

public interface LadderGame {

    List<String> toNames();

    List<String> toPrizes();

    List<List<Boolean>> toBridges();

    LadderResult play();
}
