package ma.emsi.hamidi;

public class Calculatrice {
    private IAddition addService;

    // Injection de dépendance via le constructeur
    public Calculatrice(IAddition addService) {
        this.addService = addService;
    }

    public int calcSomme(int a, int b) {
        System.out.println("**--- CalcService calc executed ---**");
        return addService.add(a, b);
    }
}