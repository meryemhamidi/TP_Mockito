import ma.emsi.hamidi.CalculatriceAire;
import ma.emsi.hamidi.Cercle;
import ma.emsi.hamidi.IForme;
import ma.emsi.hamidi.Rectangle;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculatriceAireTest {

    // Test existant (Q1 : objets réels)
    @Test
    void testAireReelle() {
        List<IForme> formes = Arrays.asList(new Cercle(2.0), new Rectangle(2.0, 4.0));
        // Note: 2^2 * PI + 2*4 = 12.56 + 8 = 20.56
        assertEquals(20.56, CalculatriceAire.aire(formes), 0.01);
    }

    // Nouveau Test (Q2 : Mockito)
    @Test
    void testAireAvecMock() {
        // 1. Créer le Mock de l'interface IForme pour simuler un Carré
        IForme carreMock = Mockito.mock(IForme.class);

        // 2. Définir le comportement du Mock (Stubbing)
        // Quand on appelle Aire(), renvoyer 4.0
        when(carreMock.Aire()).thenReturn(4.0);

        // 3. Préparer les données
        // On mélange objets réels et mock
        List<IForme> formes = Arrays.asList(new Cercle(2.0), new Rectangle(2.0, 4.0), carreMock);

        // 4. Exécuter la méthode à tester
        // Résultat attendu : 20.56 (cercle+rect) + 4.0 (mock) = 24.56
        double resultat = CalculatriceAire.aire(formes);

        // 5. Vérifications (Assertions & Verify)
        assertEquals(24.56, resultat, 0.01);

        // Vérifier que la méthode Aire() du mock a bien été appelée 1 fois par la calculatrice
        verify(carreMock, times(1)).Aire();
    }
}