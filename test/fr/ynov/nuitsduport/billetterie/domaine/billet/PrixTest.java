package fr.ynov.nuitsduport.billetterie.domaine.billet;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrixTest {

    @Test
    void refuseUnPrixNegatif() {
        assertThrows(IllegalArgumentException.class, () -> Prix.euros("-1"));
    }

    @Test
    void refuseUnMontantNul() {
        assertThrows(NullPointerException.class, () -> new Prix(null));
    }

    @Test
    void compareDeuxPrix() {
        assertTrue(Prix.euros("50").depasse(Prix.euros("49")));
        assertFalse(Prix.euros("49.00").depasse(Prix.euros("49")));
    }
}
