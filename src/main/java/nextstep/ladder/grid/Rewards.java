package nextstep.ladder.grid;

import java.util.Arrays;
import java.util.List;

public class Rewards {

    private static final String DELIMITER = ",";
    private static final int KEEP_TRAILING_EMPTY = -1;
    private static final int MAX_LENGTH = 5;

    private final List<String> rewards;

    public Rewards(String rewards) {
        this(split(rewards));
    }

    public Rewards(List<String> rewards) {
        rewards.forEach(Rewards::validateLength);
        this.rewards = List.copyOf(rewards);
    }

    private static void validateLength(String reward) {
        if (reward.isBlank() || reward.length() > MAX_LENGTH) {
            throw new RuntimeException("실행 결과는 1~" + MAX_LENGTH + "글자여야 합니다.");
        }
    }

    private static List<String> split(String rewards) {
        return Arrays.stream(rewards.split(DELIMITER, KEEP_TRAILING_EMPTY))
                .map(String::trim)
                .toList();
    }

    public String rewardAt(int position) {
        return rewards.get(position);
    }

    public int size() {
        return rewards.size();
    }

    public List<String> toStrings() {
        return rewards;
    }
}
