package nextstep.ladder;

import nextstep.ladder.engine.LadderGame;
import nextstep.ladder.engine.chain.ChainLadderGame;

/** 어떤 엔진 구현체를 쓸지 결정하는 유일한 지점. */
public class LadderGameFactory {

    private LadderGameFactory() {
    }

    public static LadderGame create(String names, String prizes, int height) {
        return new ChainLadderGame(names, prizes, height, new RandomRungGenerator());
    }
}
