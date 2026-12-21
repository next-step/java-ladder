package nextstep.ladder.view;

import java.util.Scanner;

public class InputView {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputView() {
    }

    public static String readPlayerNames() {
        System.out.println("참여할 사람 이름을 입력하세요. (이름은 쉼표(,)로 구분하세요)");
        return SCANNER.nextLine();
    }

    public static String readPrizes() {
        System.out.println();
        System.out.println("실행 결과를 입력하세요. (결과는 쉼표(,)로 구분하세요)");
        return SCANNER.nextLine();
    }

    public static int readHeight() {
        System.out.println();
        System.out.println("최대 사다리 높이는 몇 개인가요?");
        return readInt();
    }

    public static String readTarget() {
        System.out.println();
        System.out.println("결과를 보고 싶은 사람은?");
        return SCANNER.nextLine().strip();
    }

    private static int readInt() {
        try {
            return Integer.parseInt(SCANNER.nextLine().strip());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다", e);
        }
    }
}
