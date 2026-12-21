package nextstep.ladder.engine;

import java.util.Map;

public interface LadderResult {

    String prizeOf(String name);

    Map<String, String> toStrings();
}
