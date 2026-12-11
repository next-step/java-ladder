package nextstep.ladder.rungengine;

import java.util.Set;

@FunctionalInterface
public interface RungRowGenerator {

    Set<Integer> generateRow(int width);
}
