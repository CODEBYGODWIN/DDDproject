package fr.ynov.nuitsduport.billetterie.domaine.billet;

import java.util.Objects;
import java.util.UUID;

public record BilletId(UUID value) {

    public BilletId {
        Objects.requireNonNull(value, "Un billet doit avoir un identifiant");
    }

    public static BilletId generate() {
        return new BilletId(UUID.randomUUID());
    }
}
