package fr.ynov.nuitsduport.billetterie.application;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.billetterie.domaine.vente.StatutVente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteOuverte;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryVenteRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OuvrirVenteTest {

    @Test
    void ouvreEtSauvegardeLaVenteEnProduisantSonEvenement() {
        InMemoryVenteRepository ventes = new InMemoryVenteRepository();
        Vente vente = new Vente(
                VenteId.generate(),
                new JourFestival(LocalDate.of(2027, 7, 10)));
        ventes.save(vente);

        new OuvrirVente(ventes).execute(vente.id());

        assertEquals(StatutVente.OUVERTE, ventes.findById(vente.id()).orElseThrow().statut());
        assertEquals(List.of(new VenteOuverte(vente.id(), vente.jour())), vente.pullEvents());
    }
}
