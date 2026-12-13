package fr.ynov.nuitsduport.billetterie.domaine.jour;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JourFestivalTest {

    @Test
    void refuseUneDateNulle() {
        assertThrows(NullPointerException.class, () -> new JourFestival(null));
    }

    @Test
    void commenceAMinuit() {
        JourFestival jour = new JourFestival(LocalDate.of(2027, 7, 10));

        assertEquals(LocalDateTime.of(2027, 7, 10, 0, 0), jour.debut());
    }
}
