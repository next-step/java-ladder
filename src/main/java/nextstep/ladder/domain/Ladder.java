package nextstep.ladder.domain;

public class Ladder {

    private final PersonNames names;
    private final Lines lines;

    public Ladder(PersonNames names, Height height, RungStrategy strategy) {
        this(names, new Lines(height, () -> names.line(strategy)));
    }

    public Ladder(PersonNames names, Lines lines) {
        this.names = names;
        this.lines = lines;
    }

    public void draw(LadderCanvas canvas) {
        names.draw(canvas);
        lines.draw(canvas);
    }
}
