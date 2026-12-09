package nextstep.ladder.domain;

public class PersonName {

    private static final int MAXIMUM_LENGTH = 5;

    private final String value;

    public PersonName(String value) {
        if (value.isEmpty()) {
            throw new IllegalArgumentException("이름은 비어 있을 수 없습니다.");
        }
        if (value.length() > MAXIMUM_LENGTH) {
            throw new IllegalArgumentException("이름은 최대 " + MAXIMUM_LENGTH + "글자까지 가능합니다.");
        }
        this.value = value;
    }

    public void draw(LadderCanvas canvas) {
        canvas.drawName(value);
    }
}
