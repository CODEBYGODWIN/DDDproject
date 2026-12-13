package fr.ynov.nuitsduport.paiement.domaine.bracelet;

import java.util.Objects;

public class Bracelet {

    private final BraceletId id;

    public Bracelet(BraceletId id) {
        this.id = Objects.requireNonNull(id, "Un bracelet doit avoir un identifiant");
    }

    public BraceletId id() {
        return id;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Bracelet bracelet && id.equals(bracelet.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
