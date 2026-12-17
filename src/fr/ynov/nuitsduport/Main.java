package fr.ynov.nuitsduport;

import fr.ynov.nuitsduport.billetterie.application.AcheterBillet;
import fr.ynov.nuitsduport.billetterie.application.OuvrirVente;
import fr.ynov.nuitsduport.billetterie.application.RevendreBillet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletAchete;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletId;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletRevendu;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Prix;
import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.billetterie.domaine.vente.JaugeAtteinte;
import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteFermee;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteOuverte;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryBilletRepository;
import fr.ynov.nuitsduport.billetterie.infrastructure.InMemoryVenteRepository;
import fr.ynov.nuitsduport.shared.DomainEvent;
import fr.ynov.nuitsduport.shared.FestivalierId;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        InMemoryVenteRepository ventes = new InMemoryVenteRepository();
        InMemoryBilletRepository billets = new InMemoryBilletRepository();
        OuvrirVente ouvrirVente = new OuvrirVente(ventes);
        AcheterBillet acheterBillet = new AcheterBillet(ventes, billets);
        RevendreBillet revendreBillet = new RevendreBillet(billets);

        FestivalierId inesse = FestivalierId.generate();
        FestivalierId danh = FestivalierId.generate();
        FestivalierId godwin = FestivalierId.generate();

        System.out.println("Les Nuits du Port : la billetterie du samedi 10 juillet 2027.");

        Vente vente = new Vente(VenteId.generate(), new JourFestival(LocalDate.of(2027, 7, 10)));
        ventes.save(vente);

        etape("1. Le responsable de la billetterie ouvre la vente");
        ouvrirVente.execute(vente.id());
        afficher(vente.pullEvents());

        etape("2. Un festivalier achète un billet à 49 €");
        Billet billet = acheterBillet.execute(vente.id(), inesse, Prix.euros("49"));
        afficher(billet.pullEvents());
        System.out.println("   Jauge du jour : " + vente.festivaliers().festivaliers() + " / 12 000");

        etape("3. Il ne peut plus venir : il revend son billet à 45 €, le 1er juillet");
        Billet nouveau = revendreBillet.execute(billet.id(), danh, Prix.euros("45"),
                LocalDateTime.of(2027, 7, 1, 18, 0));
        afficher(billet.pullEvents());
        afficher(nouveau.pullEvents());
        System.out.println("   L'ancien billet est " + billet.statut() + ", le nouveau est " + nouveau.statut());

        etape("4. Le nouvel acheteur veut le revendre à 60 €, plus cher que son prix d'achat");
        tenter(() -> revendreBillet.execute(nouveau.id(), godwin, Prix.euros("60"),
                LocalDateTime.of(2027, 7, 2, 10, 0)));

        etape("5. Il veut le revendre au même prix, mais la veille du festival");
        tenter(() -> revendreBillet.execute(nouveau.id(), godwin, Prix.euros("45"),
                LocalDateTime.of(2027, 7, 9, 20, 0)));

        etape("6. Le premier festivalier tente de revendre une seconde fois son billet, déjà annulé");
        tenter(() -> revendreBillet.execute(billet.id(), godwin, Prix.euros("45"),
                LocalDateTime.of(2027, 7, 2, 10, 0)));
    }

    private static void etape(String titre) {
        System.out.println();
        System.out.println(titre);
    }

    private static void tenter(Runnable commande) {
        try {
            commande.run();
            System.out.println("   Acceptée");
        } catch (IllegalArgumentException | IllegalStateException refus) {
            System.out.println("   Refusée : " + refus.getMessage());
        }
    }

    private static void afficher(List<DomainEvent> evenements) {
        evenements.forEach(evenement -> System.out.println("   Événement : " + decrire(evenement)));
    }

    private static String decrire(DomainEvent evenement) {
        return switch (evenement) {
            case VenteOuverte e -> "Vente ouverte, pour le " + e.jour().date().format(DATE);
            case BilletAchete e -> "Billet acheté " + court(e.billetId()) + ", " + e.prix().euros() + " €, pour le "
                    + e.jour().date().format(DATE);
            case BilletRevendu e -> "Billet revendu " + court(e.billetId()) + ", remplacé par le billet "
                    + court(e.nouveauBilletId()) + " à " + e.prix().euros() + " €";
            case JaugeAtteinte e -> "Jauge atteinte, pour le " + e.jour().date().format(DATE);
            case VenteFermee e -> "Vente fermée, pour le " + e.jour().date().format(DATE);
            default -> evenement.toString();
        };
    }

    private static String court(BilletId id) {
        return "n°" + id.value().toString().substring(0, 8);
    }
}
