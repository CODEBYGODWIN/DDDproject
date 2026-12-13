package fr.ynov.nuitsduport.billetterie.domaine.festivalier;

import fr.ynov.nuitsduport.shared.FestivalierId;
import fr.ynov.nuitsduport.shared.FullName;

import java.time.LocalDate;
import java.util.Objects;

public class Festivalier {

    private final FestivalierId id;
    private final FullName name;
    private final String email;
    private final LocalDate dateNaissance;

    public Festivalier(FestivalierId id, FullName name, String email, LocalDate dateNaissance) {
        this.id = Objects.requireNonNull(id, "Un festivalier doit avoir un identifiant");
        this.name = name;
        this.email = email;
        this.dateNaissance = dateNaissance;
    }

    public FestivalierId id() {
        return id;
    }

    public FullName name() {
        return name;
    }

    public String email() {
        return email;
    }

    public LocalDate dateNaissance() {
        return dateNaissance;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Festivalier festivalier && id.equals(festivalier.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
