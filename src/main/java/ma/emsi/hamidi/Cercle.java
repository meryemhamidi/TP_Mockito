package ma.emsi.hamidi;

public class Cercle implements IForme{
    private double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    public double getRayon() {
        return rayon;
    }

    @Override
    public double Aire() {
        return this.getRayon() * this.getRayon() * Math.PI ;
    }
}
