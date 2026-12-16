package fr.ynov.nuitsduport.billetterie.domaine.billet;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.shared.AggregateRoot;
import fr.ynov.nuitsduport.shared.FestivalierId;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class Billet extends AggregateRoot {

    private static final Duration DELAI_MINIMUM_REVENTE = Duration.ofHours(48);

    private final BilletId id;
    private final FestivalierId acheteur;
    private final JourFestival jour;
    private final Prix prixAchat;
    private StatutBillet statut;

    public Billet(BilletId id, FestivalierId acheteur, JourFestival jour, Prix prixAchat) {
        this.id = Objects.requireNonNull(id, "Un billet doit avoir un identifiant");
        this.acheteur = Objects.requireNonNull(acheteur, "Un billet a un acheteur");
        this.jour = Objects.requireNonNull(jour, "Un billet porte sur un jour du festival");
        this.prixAchat = Objects.requireNonNull(prixAchat, "Un billet a un prix d'achat");
        this.statut = StatutBillet.VALIDE;
        record(new BilletAchete(id, acheteur, jour, prixAchat));
    }

    public Billet revendre(FestivalierId nouvelAcheteur, Prix prix, LocalDateTime le) {
        ensureValide();
        if (prix.depasse(prixAchat)) {
            throw new IllegalArgumentException("Un billet se revend au prix d'achat au maximum");
        }
        // Point chaud, encore une question pour le métier : les 48 heures se comptent-elles
        // avant le début du festival, ou avant le jour du billet ? En attendant, le jour du billet.
        if (le.isAfter(jour.debut().minus(DELAI_MINIMUM_REVENTE))) {
            throw new IllegalStateException("La revente ferme 48 heures avant le jour du billet");
        }
        statut = StatutBillet.ANNULE;
        Billet nouveau = new Billet(BilletId.generate(), nouvelAcheteur, jour, prix);
        record(new BilletRevendu(id, nouveau.id(), nouvelAcheteur, prix));
        return nouveau;
    }

    private void ensureValide() {
        if (statut != StatutBillet.VALIDE) {
            throw new IllegalStateException("Ce billet a été annulé");
        }
    }

    public BilletId id() {
        return id;
    }

    public FestivalierId acheteur() {
        return acheteur;
    }

    public JourFestival jour() {
        return jour;
    }

    public Prix prixAchat() {
        return prixAchat;
    }

    public StatutBillet statut() {
        return statut;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Billet billet && id.equals(billet.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
