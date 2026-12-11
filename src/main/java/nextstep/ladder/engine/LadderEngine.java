package nextstep.ladder.engine;

import java.util.List;

public interface LadderEngine {

    LadderResult run(List<String> names, List<String> prizes, int height);
}
