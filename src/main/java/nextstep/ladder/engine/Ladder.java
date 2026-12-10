package nextstep.ladder.engine;

import java.util.List;

public interface Ladder {

    int width();

    int move(int start);

    List<List<Boolean>> toBridges();
}
