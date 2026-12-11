package nextstep.ladder.rungengine;

@FunctionalInterface
public interface RungRowGenerator {

    RungRow generateRow(int width);
}