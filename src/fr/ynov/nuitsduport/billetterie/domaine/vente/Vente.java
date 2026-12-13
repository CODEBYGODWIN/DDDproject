package fr.ynov.nuitsduport.billetterie.domaine.vente;

import java.time.LocalDate;
import java.util.Objects;

public class Vente {

    private final VenteId id;
    private final LocalDate jourFestival;
    private boolean ouverte;

    public Vente(VenteId id, LocalDate jourFestival) {
        this.id = Objects.requireNonNull(id, "Une vente doit avoir un identifiant");
        this.jourFestival = jourFestival;
        this.ouverte = false;
    }

    public VenteId id() {
        return id;
    }

    public LocalDate jourFestival() {
        return jourFestival;
    }

    public boolean estOuverte() {
        return ouverte;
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
