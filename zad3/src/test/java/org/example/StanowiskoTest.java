package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StanowiskoTest {
    @Test
    void bazowePensje(){
        //Arrange i Act
        int pensjaPrezes = Stanowisko.PREZES.getBazowaPensja();
        int pensjaProgramista = Stanowisko.PROGRAMISTA.getBazowaPensja();
        int pensjaStazysta = Stanowisko.STAZYSTA.getBazowaPensja();

        //Assert
        assertEquals(25000, pensjaPrezes, "Pensja Prezesa powinna wynosić 25000.");
        assertEquals(8000, pensjaProgramista, "Pensja Programisty powinna wynosić 8000.");
        assertEquals(3000, pensjaStazysta, "Pensja Stażysty powinna wynosić 3000.");
    }

    @Test
    void poziomyHierarchii(){
        //Arrange i Act
        int poziomPrezes = Stanowisko.PREZES.getPozjomHierarchii();
        int poziomWiceprezes = Stanowisko.WICEPREZES.getPozjomHierarchii();
        int poziomManager = Stanowisko.MANAGER.getPozjomHierarchii();

        //Assert
        assertTrue(poziomPrezes > poziomWiceprezes, "Prezes powinien mieć wyższy poziom niż Wiceprezes.");
        assertEquals(5, poziomPrezes, "Poziom Prezesa powinien wynosić 5.");
        assertEquals(3, poziomManager, "Poziom Managera powinien wynosić 3.");
    }

}
