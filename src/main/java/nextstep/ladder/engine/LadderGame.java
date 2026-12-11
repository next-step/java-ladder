package nextstep.ladder.engine;

import java.util.List;
import java.util.Map;

public interface LadderGame {

    List<String> names();

    List<String> prizes();

    List<List<Boolean>> rows();

    String prizeOf(String name);

    Map<String, String> allResults();
}