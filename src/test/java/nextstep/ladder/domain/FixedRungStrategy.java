package nextstep.ladder.domain;

class FixedRungStrategy implements RungStrategy {

    private final Rung rung;

    FixedRungStrategy(Rung rung) {
        this.rung = rung;
    }

    @Override
    public Rung rung() {
        return rung;
    }
}
