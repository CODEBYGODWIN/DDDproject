package fr.ynov.nuitsduport.billet.billeterie.domaine.Festivalier;

import java.time.LocalDate;

import fr.ynov.nuitsduport.shared.FullName;
import fr.ynov.nuitsduport.shared.festivalierId;

public class festivalier {
    private final festivalierId id;
    private final FullName name;
    private final String email;
    private final LocalDate date_Naissance;

    public festivalier(festivalierId id, FullName name, String email, LocalDate date_Naissance) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.date_Naissance = date_Naissance;
    }

    public festivalierId id() {
        return id;
    }

    public FullName name() {
        return name;
    }

    public String email() {
        return email;
    }

    public LocalDate date_Naissance() {
        return date_Naissance;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof festivalier festivalier)) return false;
        return id.equals(festivalier.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
