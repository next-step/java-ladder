package nextstep.ladder.engine;

@FunctionalInterface
public interface LadderFactory {

    Ladder create(int width);
}
