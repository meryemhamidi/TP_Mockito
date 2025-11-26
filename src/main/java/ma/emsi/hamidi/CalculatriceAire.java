package ma.emsi.hamidi;

import java.util.List;

public class CalculatriceAire {
    public static double aire(List<IForme> formes){
        double aireTotal = 0;
        for (IForme forme : formes) {
            aireTotal += forme.Aire();
        }
        return aireTotal;
    }
}