import ma.emsi.hamidi.Additionneur;
import ma.emsi.hamidi.Calculatrice;
import ma.emsi.hamidi.IAddition;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculatriceTest {

    @Mock
    IAddition additionMock;

    // Test 1 : Avec MOCK (Simulation)
    @Test
    void testCalcSommeAvecMock() {
        // On injecte le mock
        Calculatrice calc = new Calculatrice(additionMock);

        // On définit le comportement simulé
        when(additionMock.add(10, 20)).thenReturn(30);

        // Appel et vérification
        int resultat = calc.calcSomme(10, 20);
        assertEquals(30, resultat);
        verify(additionMock).add(10, 20);
    }

    // Test 2 : Avec OBJET RÉEL (Question 2 du TP)
    @Test
    void testCalcSommeAvecVraiObjet() {
        // On injecte la vraie classe Additionneur
        IAddition vraiAdditionneur = new Additionneur();
        Calculatrice calc = new Calculatrice(vraiAdditionneur);

        // Pas de "when" ici, car c'est le vrai code qui calcule !
        int resultat = calc.calcSomme(10, 20);

        // Vérification que 10 + 20 font bien 30
        assertEquals(30, resultat);
    }
}