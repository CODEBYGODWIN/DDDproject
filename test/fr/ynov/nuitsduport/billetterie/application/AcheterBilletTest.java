package fr.ynov.nuitsduport.billetterie.application;

import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletAchete;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Prix;
import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteOuverte;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryBilletRepository;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryVenteRepository;
import fr.ynov.nuitsduport.shared.FestivalierId;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AcheterBilletTest {

    @Test
    void compteLeBilletEtSauvegardeLesDeuxAgregats() {
        InMemoryVenteRepository ventes = new InMemoryVenteRepository();
        InMemoryBilletRepository billets = new InMemoryBilletRepository();
        Vente vente = new Vente(
                VenteId.generate(),
                new JourFestival(LocalDate.of(2027, 7, 10)));
        vente.ouvrir();
        assertEquals(List.of(new VenteOuverte(vente.id(), vente.jour())), vente.pullEvents());
        ventes.save(vente);
        FestivalierId acheteur = FestivalierId.generate();
        Prix prix = Prix.euros("49");

        Billet billet = new AcheterBillet(ventes, billets)
                .execute(vente.id(), acheteur, prix);

        assertEquals(1, vente.festivaliers().festivaliers());
        assertSame(billet, billets.findById(billet.id()).orElseThrow());
        assertSame(vente, ventes.findById(vente.id()).orElseThrow());
        assertEquals(List.of(new BilletAchete(billet.id(), acheteur, vente.jour(), prix)), billet.events());
    }

    @Test
    void refuseDAcheterSiLaVenteNEstPasOuverteEtNEnregistreAucunBillet() {
        InMemoryVenteRepository ventes = new InMemoryVenteRepository();
        InMemoryBilletRepository billets = new InMemoryBilletRepository();
        Vente vente = new Vente(VenteId.generate(), new JourFestival(LocalDate.of(2027, 7, 10)));
        ventes.save(vente);
        FestivalierId acheteur = FestivalierId.generate();

        assertThrows(IllegalStateException.class, () -> new AcheterBillet(ventes, billets)
                .execute(vente.id(), acheteur, Prix.euros("49")));

        assertEquals(0, vente.festivaliers().festivaliers());
    }
}
