package nextstep.ladder.enginecore;

@FunctionalInterface
public interface LadderBuilder {

    Ladder build(Height height, Participants participants);
}
