public class MathFigurTest extends MathFigur {

    private double a;
    private double b;

    @Override
    public void initialisieren() {
        setEinheit(EINHEIT_CM);
        a = 5;
        b = 10;
    }

    @Override
    public double flaecheBerechnen() {
        return a * b;
    }

    @Override
    public double umfangBerechnen() {
        return 2 * (a + b);
    }

    public static void main(String[] args) {

        MathFigurTest r = new MathFigurTest();
        r.initialisieren();

        System.out.println("Einheit: " + r.getEinheit());
        System.out.println("Faktor: " + r.umrechenFaktor());

        System.out.println("laengenCheck(5): " + IMathFigur.laengenCheck(5));
        System.out.println("laengenCheck(-2): " + IMathFigur.laengenCheck(-2));

        System.out.println("Flaeche: " + r.flaecheBerechnen());
        System.out.println("Umfang: " + r.umfangBerechnen());
    }
}
