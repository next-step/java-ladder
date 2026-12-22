package nextstep.ladder.grid;

import java.util.List;

public class Rewards {

    private final List<Reward> rewards;

    public Rewards(List<String> rewards) {
        this.rewards = toRewards(rewards);
    }

    private static List<Reward> toRewards(List<String> rewards) {
        return rewards.stream()
                .map(Reward::new)
                .toList();
    }

    public Reward rewardAt(int position) {
        return rewards.get(position);
    }

    public int size() {
        return rewards.size();
    }

    public List<String> toStrings() {
        return rewards.stream()
                .map(Reward::toString)
                .toList();
    }
}
