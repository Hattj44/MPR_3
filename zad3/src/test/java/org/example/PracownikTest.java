package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PracownikTest {
    @Test
    void equalsHashCodeEmail() {
        //Arrange
        Pracownik p1 = new Pracownik("Jan Kowalski", "jan.kowalski@gmail.com", "TechCorp", Stanowisko.PROGRAMISTA, 9000);
        Pracownik p2 = new Pracownik("Jan Kowalski", "jan.kowalski@gmail.com", "TechCorp", Stanowisko.PROGRAMISTA, 9000);

        Pracownik p3 = new Pracownik("Anna Nowak", "jan.kowalski@gmail.com", "CCCorp", Stanowisko.MANAGER, 15000);

        Pracownik p4 = new Pracownik("Anna Nowak", "anna.nowak@gmail.com", "TechCorp", Stanowisko.PROGRAMISTA, 9000);

        //Assert equals
        assertEquals(p1, p2, "Obiekty z tym samym adresem email powinny być równe");
        assertEquals(p1, p3, "Obiekty z tym samym adresem email, ale różnymi danymi, powinny być równe");
        assertNotEquals(p1, p4, "Obiekty z różnymi adresami email nie powinny być równe");

        //Assert HashCode
        assertEquals(p1.hashCode(), p2.hashCode(), "Hash kody powinny być równe dla równych obiektów");
        assertEquals(p1.hashCode(), p3.hashCode(), "Hash kody powinny być równe, gdy adres email jest ten sam");
        assertNotEquals(p1.hashCode(), p4.hashCode(), "Hash kody powinny być różne, gdy adres email jest inny");
    }

    @Test
    void PoprawnoscToString() {
        //Arrange
        Pracownik p = new Pracownik("Roman Świtała", "roman@gmail.com", "TechCorp", Stanowisko.PROGRAMISTA, 9500.0);

        //Act
        String result = p.toString();

        //Assert
        assertTrue(result.contains("imieNazwisko='Roman Świtała'"));
        assertTrue(result.contains("adresEmail='roman@gmail.com'"));
        assertTrue(result.contains("stanowiskoSluzbowe=PROGRAMISTA"));
        assertTrue(result.contains("wysokoscWynagrodzenia=9500.0"));
    }
}
