package fr.ynov.nuitsduport.paiement.domaine.bracelet;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BraceletTest {

    @Test
    void deuxObjetsAvecLeMemeIdentifiantSontEgaux() {
        var id = new BraceletId("PUCE-0001");

        assertEquals(new Bracelet(id), new Bracelet(id));
        assertEquals(new Bracelet(id).hashCode(), new Bracelet(id).hashCode());
    }

    @Test
    void deuxObjetsAvecDesIdentifiantsDifferentsNeSontPasEgaux() {
        assertNotEquals(new Bracelet(new BraceletId("PUCE-0001")), new Bracelet(new BraceletId("PUCE-0002")));
    }

    @Test
    void refuseUnIdentifiantNul() {
        assertThrows(NullPointerException.class, () -> new Bracelet(null));
    }
}
