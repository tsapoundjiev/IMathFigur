public abstract class MathFigur implements IMathFigur {

    private int einheit;

    public MathFigur() {
        this.einheit = EINHEIT_CM;
    }

    @Override
    public void setEinheit(int einheit) {
        if (einheit != EINHEIT_MM &&
                einheit != EINHEIT_CM &&
                einheit != EINHEIT_M &&
                einheit != EINHEIT_KM) {

            this.einheit = EINHEIT_CM;
        } else {
            this.einheit = einheit;
        }
    }

    @Override
    public int getEinheit() {
        return this.einheit;
    }

    protected double inMeter(double laenge) {
        return laenge * umrechenFaktor();
    }

    @Override
    public abstract void initialisieren();

    @Override
    public abstract double flaecheBerechnen();

    @Override
    public abstract double umfangBerechnen();
}