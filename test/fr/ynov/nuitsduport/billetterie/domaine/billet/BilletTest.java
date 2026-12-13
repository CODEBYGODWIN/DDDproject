package fr.ynov.nuitsduport.billetterie.domaine.billet;

import fr.ynov.nuitsduport.shared.FullName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BilletTest {

    @Test
    void deuxObjetsAvecLeMemeIdentifiantSontEgaux() {
        var id = BilletId.generate();

        assertEquals(new Billet(id, new FullName("Inès", "Martin"), "Port", "2027-07-10"), new Billet(id, new FullName("Inès", "Martin"), "Port", "2027-07-10"));
        assertEquals(new Billet(id, new FullName("Inès", "Martin"), "Port", "2027-07-10").hashCode(), new Billet(id, new FullName("Inès", "Martin"), "Port", "2027-07-10").hashCode());
    }

    @Test
    void deuxObjetsAvecDesIdentifiantsDifferentsNeSontPasEgaux() {
        assertNotEquals(new Billet(BilletId.generate(), new FullName("Inès", "Martin"), "Port", "2027-07-10"), new Billet(BilletId.generate(), new FullName("Inès", "Martin"), "Port", "2027-07-10"));
    }

    @Test
    void refuseUnIdentifiantNul() {
        assertThrows(NullPointerException.class, () -> new Billet(null, new FullName("Inès", "Martin"), "Port", "2027-07-10"));
    }
}
