package fr.ynov.nuitsduport.billetterie.domaine.vente;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VenteTest {

    private static final JourFestival JOUR = new JourFestival(LocalDate.of(2027, 7, 10));

    private Vente venteOuverte() {
        Vente vente = new Vente(VenteId.generate(), JOUR);
        vente.ouvrir();
        vente.pullEvents();
        return vente;
    }

    @Test
    void deuxVentesAvecLeMemeIdentifiantSontEgales() {
        VenteId id = VenteId.generate();

        assertEquals(new Vente(id, JOUR), new Vente(id, JOUR));
        assertNotEquals(new Vente(VenteId.generate(), JOUR), new Vente(VenteId.generate(), JOUR));
    }

    @Test
    void ouvrirEnregistreVenteOuverte() {
        Vente vente = new Vente(VenteId.generate(), JOUR);

        vente.ouvrir();

        assertEquals(StatutVente.OUVERTE, vente.statut());
        assertEquals(List.of(new VenteOuverte(vente.id(), JOUR)), vente.events());
    }

    @Test
    void refuseDeVendreAvantLOuverture() {
        Vente vente = new Vente(VenteId.generate(), JOUR);

        assertThrows(IllegalStateException.class, vente::vendreUnBillet);
    }

    @Test
    void le12000eBilletFermeLaVente() {
        Vente vente = venteOuverte();

        for (int i = 0; i < Jauge.CAPACITE; i++) {
            vente.vendreUnBillet();
        }

        assertEquals(StatutVente.FERMEE, vente.statut());
        assertEquals(List.of(new JaugeAtteinte(vente.id(), JOUR), new VenteFermee(vente.id(), JOUR)), vente.events());
    }

    @Test
    void R1_refuseLe12001eBillet() {
        Vente vente = venteOuverte();
        for (int i = 0; i < Jauge.CAPACITE; i++) {
            vente.vendreUnBillet();
        }

        assertThrows(IllegalStateException.class, vente::vendreUnBillet);
        assertEquals(new Jauge(Jauge.CAPACITE), vente.festivaliers());
    }

    @Test
    void fermerEnregistreVenteFermee() {
        Vente vente = venteOuverte();

        vente.fermer();

        assertEquals(List.of(new VenteFermee(vente.id(), JOUR)), vente.events());
    }
}
