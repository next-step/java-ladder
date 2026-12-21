package nextstep.ladder.view;

import nextstep.ladder.domain.GameResult;
import nextstep.ladder.domain.Prize;

public class ResultView {

    private static final String HEADER = "실행 결과";

    private ResultView() {
    }

    public static void printPrize(Prize prize) {
        System.out.println();
        System.out.println(HEADER);
        System.out.println(prize.value());
    }

    public static void printAll(GameResult result) {
        System.out.println();
        System.out.println(HEADER);
        result.all().forEach((name, prize) -> System.out.println(name.value() + " : " + prize.value()));
    }
}
