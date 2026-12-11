package nextstep.ladder.bitengine;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import nextstep.ladder.engine.LadderGame;

public class BitLadderGame implements LadderGame {

    private static final int MINIMUM_PARTICIPANT_COUNT = 2;
    private static final int MAXIMUM_NAME_LENGTH = 5;

    private final List<String> names;
    private final List<String> prizes;
    private final BitLadder ladder;

    public BitLadderGame(List<String> names, List<String> prizes, List<List<Boolean>> rows) {
        this(names, prizes, new BitLadder(rows.stream().map(RungRow::new).toList()));
    }

    public BitLadderGame(List<String> names, List<String> prizes, BitLadder ladder) {
        List<String> trimmedNames = trimAll(names, "이름은 비어 있을 수 없습니다.");
        List<String> trimmedPrizes = trimAll(prizes, "실행 결과는 비어 있을 수 없습니다.");
        validateNames(trimmedNames);
        validateCountMatch(trimmedNames, trimmedPrizes);
        validateLadderWidth(trimmedNames.size(), ladder);
        this.names = trimmedNames;
        this.prizes = trimmedPrizes;
        this.ladder = ladder;
    }

    private static List<String> trimAll(List<String> values, String blankMessage) {
        return values.stream()
                .map(value -> trim(value, blankMessage))
                .toList();
    }

    private static String trim(String value, String blankMessage) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(blankMessage);
        }
        return value.trim();
    }

    private static void validateNames(List<String> names) {
        if (names.size() < MINIMUM_PARTICIPANT_COUNT) {
            throw new IllegalArgumentException("참여자는 최소 " + MINIMUM_PARTICIPANT_COUNT + "명 이상이어야 합니다.");
        }
        boolean tooLong = names.stream()
                .anyMatch(name -> name.length() > MAXIMUM_NAME_LENGTH);
        if (tooLong) {
            throw new IllegalArgumentException("이름은 최대 " + MAXIMUM_NAME_LENGTH + "글자까지 가능합니다.");
        }
    }

    private static void validateCountMatch(List<String> names, List<String> prizes) {
        if (names.size() != prizes.size()) {
            throw new IllegalArgumentException("실행 결과 개수는 참여자 수와 같아야 합니다.");
        }
    }

    private static void validateLadderWidth(int width, BitLadder ladder) {
        if (!ladder.fits(width)) {
            throw new IllegalArgumentException("가로대 개수는 참여자 수보다 1 작아야 합니다.");
        }
    }

    @Override
    public List<String> names() {
        return names;
    }

    @Override
    public List<String> prizes() {
        return prizes;
    }

    @Override
    public List<List<Boolean>> rows() {
        return ladder.rows();
    }

    @Override
    public String prizeOf(String name) {
        int start = names.indexOf(name);
        if (start < 0) {
            throw new IllegalArgumentException("존재하지 않는 참여자입니다: " + name);
        }
        return prizes.get(ladder.climb(start));
    }

    @Override
    public Map<String, String> allResults() {
        Map<String, String> results = new LinkedHashMap<>();
        names.forEach(name -> results.put(name, prizeOf(name)));
        return Collections.unmodifiableMap(results);
    }
}