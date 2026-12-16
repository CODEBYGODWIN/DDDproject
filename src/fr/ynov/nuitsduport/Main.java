package fr.ynov.nuitsduport;

import fr.ynov.nuitsduport.billetterie.application.AcheterBillet;
import fr.ynov.nuitsduport.billetterie.application.OuvrirVente;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Prix;
import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryBilletRepository;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryVenteRepository;
import fr.ynov.nuitsduport.shared.DomainEvent;
import fr.ynov.nuitsduport.shared.FestivalierId;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        var ventes = new InMemoryVenteRepository();
        var billets = new InMemoryBilletRepository();
        JourFestival jour = new JourFestival(LocalDate.of(2027, 7, 10));
        Vente vente = new Vente(VenteId.generate(), jour);
        ventes.save(vente);

        OuvrirVente ouvrirVente = new OuvrirVente(ventes);
        AcheterBillet acheterBillet = new AcheterBillet(ventes, billets);

        ouvrirVente.execute(vente.id());
        afficher(vente.pullEvents());

        Billet billet = acheterBillet.execute(
                vente.id(),
                FestivalierId.generate(),
                Prix.euros("49"));
        afficher(billet.pullEvents());
        afficher(vente.pullEvents());
    }

    private static void afficher(List<DomainEvent> evenements) {
        evenements.forEach(System.out::println);
    }
}
