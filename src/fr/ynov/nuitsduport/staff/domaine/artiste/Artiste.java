package fr.ynov.nuitsduport.staff.domaine.artiste;

import java.util.Objects;

public class Artiste {

    private final ArtisteId id;
    private String name;

    public Artiste(ArtisteId id, String name) {
        this.id = Objects.requireNonNull(id, "Un artiste doit avoir un identifiant");
        this.name = name;
    }

    public ArtisteId id() {
        return id;
    }

    public String name() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Artiste artiste && id.equals(artiste.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
