package nextstep.ladder.engine;

import java.util.List;
import java.util.Map;

/**
 * 사다리 게임 엔진. UI 는 이 인터페이스만 보고 개발한다.
 * 엔진이 내부를 어떤 자료구조로 들고 있든 여기 드러나지 않는다.
 */
public interface LadderGame {

    /** 정규화된 참여자 이름. 입력 순서를 지킨다. */
    List<String> names();

    /** 실행 결과(상품). 입력 순서를 지킨다. */
    List<String> prizes();

    /** [줄][칸] 발판 유무. 칸 수는 참여자 수 - 1 이다. */
    boolean[][] rungs();

    /** 사다리를 타고 이름마다 받은 상품을 돌려준다. */
    Map<String, String> play();
}
