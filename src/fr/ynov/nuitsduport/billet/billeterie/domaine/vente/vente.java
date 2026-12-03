package fr.ynov.nuitsduport.billet.billeterie.domaine.vente;

import java.time.LocalDate;


public class vente {
    private final venetId identifiant;
    private final LocalDate jourFestival;
    private boolean ouverte;

    public vente(venetId id, LocalDate jourFestival) {
        this.identifiant = id;
        this.jourFestival = jourFestival;
        this.ouverte = false;
    }

    public venetId id() { return identifiant; }
    public LocalDate festivalDay() { return jourFestival; }
    public boolean isOpen() { return ouverte; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof vente other)) return false;
        return identifiant.equals(other.identifiant);
    }

    @Override
    public int hashCode() {
        return identifiant.hashCode();
    }
}
