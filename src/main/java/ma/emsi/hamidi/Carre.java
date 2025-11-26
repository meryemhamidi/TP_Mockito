package ma.emsi.hamidi;

public class Carre {
    private double cote;

    public Carre(double cote) {
        this.cote = cote;
    }

    public double getCote() {
        return cote;
    }

    public double Aire() {
        return this.getCote() * this.getCote();
    }
}