package fr.ynov.nuitsduport.billetterie.domaine.vente;

import java.util.Objects;
import java.util.UUID;

public record VenteId(UUID value) {

    public VenteId {
        Objects.requireNonNull(value, "Une vente doit avoir un identifiant");
    }

    public static VenteId generate() {
        return new VenteId(UUID.randomUUID());
    }
}
