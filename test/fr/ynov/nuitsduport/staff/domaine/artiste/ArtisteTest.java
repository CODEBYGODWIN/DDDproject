package fr.ynov.nuitsduport.staff.domaine.artiste;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;


class ArtisteTest {

    @Test
    void deuxObjetsAvecLeMemeIdentifiantSontEgaux() {
        var id = ArtisteId.generate();

        assertEquals(new Artiste(id, "Les Marins"), new Artiste(id, "Les Marins"));
        assertEquals(new Artiste(id, "Les Marins").hashCode(), new Artiste(id, "Les Marins").hashCode());
    }

    @Test
    void deuxObjetsAvecDesIdentifiantsDifferentsNeSontPasEgaux() {
        assertNotEquals(new Artiste(ArtisteId.generate(), "Les Marins"), new Artiste(ArtisteId.generate(), "Les Marins"));
    }

    @Test
    void refuseUnIdentifiantNul() {
        assertThrows(NullPointerException.class, () -> new Artiste(null, "Les Marins"));
    }
}
