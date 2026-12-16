package fr.ynov.nuitsduport.billetterie.domaine.vente;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JaugeTest {

    @Test
    void refuseUnNombreNegatif() {
        assertThrows(IllegalArgumentException.class, () -> new Jauge(-1));
    }

    @Test
    void refuseDeDepasser12000Festivaliers() {
        assertThrows(IllegalArgumentException.class, () -> new Jauge(12_001));
        assertThrows(IllegalArgumentException.class, () -> new Jauge(12_000).plusUn());
    }

    @Test
    void estAtteinteA12000Festivaliers() {
        assertFalse(new Jauge(11_999).estAtteinte());
        assertTrue(new Jauge(11_999).plusUn().estAtteinte());
    }
}
