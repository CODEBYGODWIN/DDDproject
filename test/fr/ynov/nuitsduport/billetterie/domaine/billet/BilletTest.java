package fr.ynov.nuitsduport.billetterie.domaine.billet;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.shared.FestivalierId;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BilletTest {

    private static final JourFestival JOUR = new JourFestival(LocalDate.of(2027, 7, 10));
    private static final Prix PRIX = Prix.euros("49");
    private static final LocalDateTime UNE_SEMAINE_AVANT = LocalDateTime.of(2027, 7, 3, 12, 0);

    private final FestivalierId inesse = FestivalierId.generate();
    private final FestivalierId danh = FestivalierId.generate();

    private Billet billetDInesse() {
        Billet billet = new Billet(BilletId.generate(), inesse, JOUR, PRIX);
        billet.pullEvents();
        return billet;
    }

    @Test
    void deuxBilletsAvecLeMemeIdentifiantSontEgaux() {
        BilletId id = BilletId.generate();

        assertEquals(new Billet(id, inesse, JOUR, PRIX), new Billet(id, danh, JOUR, PRIX));
        assertNotEquals(new Billet(BilletId.generate(), inesse, JOUR, PRIX),
                new Billet(BilletId.generate(), inesse, JOUR, PRIX));
    }

    @Test
    void acheterEnregistreBilletAchete() {
        Billet billet = new Billet(BilletId.generate(), inesse, JOUR, PRIX);

        assertEquals(List.of(new BilletAchete(billet.id(), inesse, JOUR, PRIX)), billet.events());
    }

    @Test
    void R3_unBilletRevenduEstAnnuleEtLAcheteurEnRecoitUnNouveau() {
        Billet billet = billetDInesse();

        Billet nouveau = billet.revendre(danh, PRIX, UNE_SEMAINE_AVANT);

        assertEquals(StatutBillet.ANNULE, billet.statut());
        assertEquals(StatutBillet.VALIDE, nouveau.statut());
        assertEquals(danh, nouveau.acheteur());
        assertNotEquals(billet.id(), nouveau.id());
        assertEquals(List.of(new BilletRevendu(billet.id(), nouveau.id(), danh, PRIX)), billet.events());
    }

    @Test
    void R2_refuseUneReventeAuDessusDuPrixDAchat() {
        Billet billet = billetDInesse();

        assertThrows(IllegalArgumentException.class,
                () -> billet.revendre(danh, Prix.euros("49.01"), UNE_SEMAINE_AVANT));
        assertEquals(StatutBillet.VALIDE, billet.statut());
        assertEquals(List.of(), billet.events());
    }

    @Test
    void R2_accepteUneReventeJusquA48HeuresAvant() {
        Billet billet = billetDInesse();

        billet.revendre(danh, PRIX, LocalDateTime.of(2027, 7, 8, 0, 0));

        assertEquals(StatutBillet.ANNULE, billet.statut());
    }

    @Test
    void R2_refuseUneReventeAMoinsDe48HeuresAvant() {
        Billet billet = billetDInesse();

        assertThrows(IllegalStateException.class,
                () -> billet.revendre(danh, PRIX, LocalDateTime.of(2027, 7, 8, 0, 1)));
        assertEquals(StatutBillet.VALIDE, billet.statut());
    }

    @Test
    void refuseDeRevendreUnBilletAnnule() {
        Billet billet = billetDInesse();
        billet.revendre(danh, PRIX, UNE_SEMAINE_AVANT);

        assertThrows(IllegalStateException.class,
                () -> billet.revendre(inesse, PRIX, UNE_SEMAINE_AVANT));
    }
}
