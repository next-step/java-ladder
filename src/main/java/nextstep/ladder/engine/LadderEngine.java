package nextstep.ladder.engine;

import java.util.List;

public interface LadderEngine {

    LadderGame create(List<String> names, List<String> prizes, int height);
}
