package nextstep.ladder.engine;

import java.util.List;
import java.util.Map;

public interface LadderResult {

    List<String> participantNames();

    List<List<Boolean>> lines();

    List<String> prizeNames();

    String prizeOf(String name);

    Map<String, String> allResults();
}
