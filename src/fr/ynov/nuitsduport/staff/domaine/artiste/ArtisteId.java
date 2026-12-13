package fr.ynov.nuitsduport.staff.domaine.artiste;

import java.util.Objects;
import java.util.UUID;

public record ArtisteId(UUID value) {

    public ArtisteId {
        Objects.requireNonNull(value, "Un artiste doit avoir un identifiant");
    }

    public static ArtisteId generate() {
        return new ArtisteId(UUID.randomUUID());
    }
}
