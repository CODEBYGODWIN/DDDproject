package fr.ynov.nuitsduport.billetterie.domaine.vente;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.shared.AggregateRoot;

import java.util.Objects;

public class Vente extends AggregateRoot {

    private final VenteId id;
    private final JourFestival jour;
    private StatutVente statut;
    private Jauge festivaliers;

    public Vente(VenteId id, JourFestival jour) {
        this.id = Objects.requireNonNull(id, "Une vente doit avoir un identifiant");
        this.jour = Objects.requireNonNull(jour, "Une vente porte sur un jour du festival");
        this.statut = StatutVente.EN_PREPARATION;
        this.festivaliers = Jauge.VIDE;
    }

    public void ouvrir() {
        if (statut != StatutVente.EN_PREPARATION) {
            throw new IllegalStateException("Cette vente a déjà été ouverte");
        }
        statut = StatutVente.OUVERTE;
        record(new VenteOuverte(id, jour));
    }

    public void vendreUnBillet() {
        ensureOuverte();
        festivaliers = festivaliers.plusUn();
        if (festivaliers.estAtteinte()) {
            record(new JaugeAtteinte(id, jour));
            fermer();
        }
    }

    public void fermer() {
        ensureOuverte();
        statut = StatutVente.FERMEE;
        record(new VenteFermee(id, jour));
    }

    private void ensureOuverte() {
        if (statut != StatutVente.OUVERTE) {
            throw new IllegalStateException("La vente n'est pas ouverte");
        }
    }

    public VenteId id() {
        return id;
    }

    public JourFestival jour() {
        return jour;
    }

    public StatutVente statut() {
        return statut;
    }

    public Jauge festivaliers() {
        return festivaliers;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Vente vente && id.equals(vente.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
