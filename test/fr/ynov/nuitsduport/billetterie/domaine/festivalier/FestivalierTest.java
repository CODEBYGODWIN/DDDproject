package fr.ynov.nuitsduport.billetterie.domaine.festivalier;

import fr.ynov.nuitsduport.shared.FestivalierId;
import fr.ynov.nuitsduport.shared.FullName;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FestivalierTest {

    @Test
    void deuxObjetsAvecLeMemeIdentifiantSontEgaux() {
        var id = FestivalierId.generate();

        assertEquals(new Festivalier(id, new FullName("Inès", "Martin"), "ines@example.com", LocalDate.of(2000, 1, 1)), new Festivalier(id, new FullName("Inès", "Martin"), "ines@example.com", LocalDate.of(2000, 1, 1)));
        assertEquals(new Festivalier(id, new FullName("Inès", "Martin"), "ines@example.com", LocalDate.of(2000, 1, 1)).hashCode(), new Festivalier(id, new FullName("Inès", "Martin"), "ines@example.com", LocalDate.of(2000, 1, 1)).hashCode());
    }

    @Test
    void deuxObjetsAvecDesIdentifiantsDifferentsNeSontPasEgaux() {
        assertNotEquals(new Festivalier(FestivalierId.generate(), new FullName("Inès", "Martin"), "ines@example.com", LocalDate.of(2000, 1, 1)), new Festivalier(FestivalierId.generate(), new FullName("Inès", "Martin"), "ines@example.com", LocalDate.of(2000, 1, 1)));
    }

    @Test
    void refuseUnIdentifiantNul() {
        assertThrows(NullPointerException.class, () -> new Festivalier(null, new FullName("Inès", "Martin"), "ines@example.com", LocalDate.of(2000, 1, 1)));
    }
}
