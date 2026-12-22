package nextstep.ladder.grid;

public class Reward {

    private static final int MAX_LENGTH = 5;

    private final String reward;

    public Reward(String reward) {
        validateLength(reward);
        this.reward = reward;
    }

    private void validateLength(String reward) {
        if (reward.isBlank() || reward.length() > MAX_LENGTH) {
            throw new RuntimeException("실행 결과는 1~" + MAX_LENGTH + "글자여야 합니다.");
        }
    }

    @Override
    public String toString() {
        return reward;
    }
}
