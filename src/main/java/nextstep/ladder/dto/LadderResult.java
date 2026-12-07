package nextstep.ladder.dto;

import java.util.List;

public record LadderResult(List<String> names, List<List<Boolean>> lines) {
}
