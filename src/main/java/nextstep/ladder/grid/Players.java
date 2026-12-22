package nextstep.ladder.grid;

import java.util.HashSet;
import java.util.List;

public class Players {

    private static final int MIN_COUNT = 2;
    private static final int NOT_FOUND = -1;

    private final List<Player> players;

    public Players(List<String> names) {
        List<Player> players = toPlayers(names);
        validateCount(players);
        validateNotDuplicated(players);
        this.players = players;
    }

    private static List<Player> toPlayers(List<String> names) {
        return names.stream()
                .map(Player::new)
                .toList();
    }

    private void validateCount(List<Player> players) {
        if (players.size() < MIN_COUNT) {
            throw new RuntimeException("참여자는 " + MIN_COUNT + "명 이상이어야 합니다.");
        }
    }

    private void validateNotDuplicated(List<Player> players) {
        if (new HashSet<>(players).size() != players.size()) {
            throw new RuntimeException("같은 이름이 있습니다.");
        }
    }

    public int indexOf(String name) {
        int index = players.indexOf(new Player(name));
        if (index == NOT_FOUND) {
            throw new RuntimeException(name + "은(는) 참여자가 아닙니다.");
        }
        return index;
    }

    public Player playerAt(int position) {
        return players.get(position);
    }

    public int size() {
        return players.size();
    }

    public List<String> toStrings() {
        return players.stream()
                .map(Player::toString)
                .toList();
    }
}
