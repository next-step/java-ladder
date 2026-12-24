package nextstep.ladder.view;

import java.util.Map;

public class ResultView {

    private static final String HEADER = "실행 결과";

    private ResultView() {
    }

    public static void printPrize(String prize) {
        System.out.println();
        System.out.println(HEADER);
        System.out.println(prize);
    }

    public static void printAll(Map<String, String> result) {
        System.out.println();
        System.out.println(HEADER);
        result.forEach((name, prize) -> System.out.println(name + " : " + prize));
    }
}
