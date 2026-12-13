package fr.ynov.nuitsduport.shared;

import java.util.Objects;
import java.util.UUID;

public record FestivalierId(UUID value) {

    public FestivalierId {
        Objects.requireNonNull(value, "Un festivalier doit avoir un identifiant");
    }

    public static FestivalierId generate() {
        return new FestivalierId(UUID.randomUUID());
    }
}
