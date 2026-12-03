package fr.ynov.nuitsduport.billet.billeterie.domaine.Bracelet;

import java.util.Objects;


public class Bracelet {
    private final BraceletId id;

    public Bracelet(BraceletId id) {
        this.id = Objects.requireNonNull(id, "id obligatoire");
    }

    public BraceletId id() { return id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bracelet other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
