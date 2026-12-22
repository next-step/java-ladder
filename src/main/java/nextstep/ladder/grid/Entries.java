package nextstep.ladder.grid;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Entries {

    private final Players players;
    private final Rewards rewards;

    public Entries(List<String> names, List<String> rewards) {
        this(new Players(names), new Rewards(rewards));
    }

    public Entries(Players players, Rewards rewards) {
        validateSameCount(players, rewards);
        this.players = players;
        this.rewards = rewards;
    }

    private void validateSameCount(Players players, Rewards rewards) {
        if (players.size() != rewards.size()) {
            throw new RuntimeException("참여자 수와 실행 결과 수가 같아야 합니다.");
        }
    }

    public int size() {
        return players.size();
    }

    public List<String> toNames() {
        return players.toStrings();
    }

    public List<String> toPrizes() {
        return rewards.toStrings();
    }

    public GridLadderResult match(GridLadder ladder) {
        Map<String, String> results = new LinkedHashMap<>();
        for (int start = 0; start < size(); start++) {
            Player player = players.playerAt(start);
            Reward reward = rewards.rewardAt(ladder.move(start));
            results.put(player.toString(), reward.toString());
        }
        return new GridLadderResult(results);
    }
}
