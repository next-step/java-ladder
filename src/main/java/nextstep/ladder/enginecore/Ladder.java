package nextstep.ladder.enginecore;

public interface Ladder {

    Position climb(Position startPosition);

    EndPositions endPositions();

    LadderShape render();
}
