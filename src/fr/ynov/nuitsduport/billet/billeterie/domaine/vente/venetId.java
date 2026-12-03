package fr.ynov.nuitsduport.billet.billeterie.domaine.vente;

import java.util.Objects;
import java.util.UUID;


public record venetId(UUID value) {
    public venetId {
        Objects.requireNonNull(value, "Une vente doit avoir un identifiant");
    }

    public static venetId generate() {
        return new venetId(UUID.randomUUID());
    }
}
