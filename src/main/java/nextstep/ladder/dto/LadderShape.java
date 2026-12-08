package nextstep.ladder.dto;

import java.util.List;

public record LadderShape(List<String> names, List<LineShape> lines, List<String> prizes) {
}
