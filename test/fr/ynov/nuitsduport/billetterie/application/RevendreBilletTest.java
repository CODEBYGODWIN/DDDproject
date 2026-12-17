package fr.ynov.nuitsduport.billetterie.application;

import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletId;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletRevendu;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Prix;
import fr.ynov.nuitsduport.billetterie.domaine.billet.StatutBillet;
import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryBilletRepository;
import fr.ynov.nuitsduport.shared.FestivalierId;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RevendreBilletTest {

    private static final JourFestival JOUR = new JourFestival(LocalDate.of(2027, 7, 10));
    private static final LocalDateTime UNE_SEMAINE_AVANT = LocalDateTime.of(2027, 7, 3, 12, 0);

    private final InMemoryBilletRepository billets = new InMemoryBilletRepository();
    private final FestivalierId nouvelAcheteur = FestivalierId.generate();

    private Billet billetEnregistre() {
        Billet billet = new Billet(BilletId.generate(), FestivalierId.generate(), JOUR, Prix.euros("49"));
        billet.pullEvents();
        billets.save(billet);
        return billet;
    }

    @Test
    void annuleLAncienBilletEtEnregistreLeNouveau() {
        Billet billet = billetEnregistre();

        Billet nouveau = new RevendreBillet(billets)
                .execute(billet.id(), nouvelAcheteur, Prix.euros("45"), UNE_SEMAINE_AVANT);

        assertEquals(StatutBillet.ANNULE, billets.findById(billet.id()).orElseThrow().statut());
        assertEquals(nouvelAcheteur, billets.findById(nouveau.id()).orElseThrow().acheteur());
        assertEquals(List.of(new BilletRevendu(billet.id(), nouveau.id(), nouvelAcheteur, Prix.euros("45"))),
                billet.events());
    }

    @Test
    void refuseUneReventeAuDessusDuPrixDAchatEtNEnregistreRien() {
        Billet billet = billetEnregistre();

        assertThrows(IllegalArgumentException.class, () -> new RevendreBillet(billets)
                .execute(billet.id(), nouvelAcheteur, Prix.euros("60"), UNE_SEMAINE_AVANT));

        assertEquals(StatutBillet.VALIDE, billet.statut());
        assertTrue(billet.events().isEmpty());
    }

    @Test
    void refuseUnBilletInconnu() {
        assertThrows(IllegalArgumentException.class, () -> new RevendreBillet(billets)
                .execute(BilletId.generate(), nouvelAcheteur, Prix.euros("45"), UNE_SEMAINE_AVANT));
    }
}
