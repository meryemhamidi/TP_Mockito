package ma.emsi.hamidi;

public class Rectangle implements IForme{
    private double hauteur;
    private double largeur;

    public Rectangle(double hauteur, double largeur) {
        this.hauteur = hauteur;
        this.largeur = largeur;
    }

    public double getHauteur() {
        return hauteur;
    }


    public double getLargeur() {
        return largeur;
    }

    @Override
    public double Aire() {
        return this.getHauteur() * this.getLargeur();
    }
}