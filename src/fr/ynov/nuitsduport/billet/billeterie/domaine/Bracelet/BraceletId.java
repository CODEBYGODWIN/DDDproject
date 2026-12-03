package fr.ynov.nuitsduport.billet.billeterie.domaine.Bracelet;

import java.util.Objects;

public record BraceletId(String chipNumber) {
    public BraceletId {
        Objects.requireNonNull(chipNumber, "Un bracelet doit avoir un numéro de puce");
        if (chipNumber.isBlank()) {
            throw new IllegalArgumentException("Le numéro de puce ne peut pas être vide");
        }
    }
}
