package nextstep.ladder.domain;

import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PersonNamesTest {

    @Test
    @DisplayName("이름 목록으로 만들 수 있다")
    void 이름_목록으로_만들_수_있다() {
        List<PersonName> names = List.of(new PersonName("pobi"), new PersonName("honux"));

        assertThatCode(() -> new PersonNames(names)).doesNotThrowAnyException();
    }
}
