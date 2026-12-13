package fr.ynov.nuitsduport.billetterie.domaine.vente;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VenteTest {

    @Test
    void deuxObjetsAvecLeMemeIdentifiantSontEgaux() {
        var id = VenteId.generate();

        assertEquals(new Vente(id, LocalDate.of(2027, 7, 10)), new Vente(id, LocalDate.of(2027, 7, 10)));
        assertEquals(new Vente(id, LocalDate.of(2027, 7, 10)).hashCode(), new Vente(id, LocalDate.of(2027, 7, 10)).hashCode());
    }

    @Test
    void deuxObjetsAvecDesIdentifiantsDifferentsNeSontPasEgaux() {
        assertNotEquals(new Vente(VenteId.generate(), LocalDate.of(2027, 7, 10)), new Vente(VenteId.generate(), LocalDate.of(2027, 7, 10)));
    }

    @Test
    void refuseUnIdentifiantNul() {
        assertThrows(NullPointerException.class, () -> new Vente(null, LocalDate.of(2027, 7, 10)));
    }
}
