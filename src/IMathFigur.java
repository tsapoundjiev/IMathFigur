public interface IMathFigur {
    int EINHEIT_MM = 1;
    int EINHEIT_CM = 2;
    int EINHEIT_M  = 3;
    int EINHEIT_KM = 4;

    void initialisieren();

    double flaecheBerechnen();

    double umfangBerechnen();

    void setEinheit(int einheit);

    int getEinheit();

    static boolean laengenCheck(double laenge) {
        return laenge > 0.0;
    }

    default double umrechenFaktor() {
        int e = getEinheit();

        if (e == EINHEIT_MM) {
            return 0.001;
        } else if (e == EINHEIT_CM) {
            return 0.01;
        } else if (e == EINHEIT_M) {
            return 1.0;
        } else if (e == EINHEIT_KM) {
            return 1000.0;
        }

        return 1.0;
    }
}