package fr.ynov.nuitsduport.billetterie.domaine.billet;

import fr.ynov.nuitsduport.shared.FullName;

import java.util.Objects;

public class Billet {

    private final BilletId id;
    private FullName name;
    private String lieu;
    private String date;

    public Billet(BilletId id, FullName name, String lieu, String date) {
        this.id = Objects.requireNonNull(id, "Un billet doit avoir un identifiant");
        this.name = name;
        this.lieu = lieu;
        this.date = date;
    }

    public BilletId id() {
        return id;
    }

    public FullName name() {
        return name;
    }

    public String lieu() {
        return lieu;
    }

    public String date() {
        return date;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Billet billet && id.equals(billet.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
