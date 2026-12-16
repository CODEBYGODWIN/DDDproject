package fr.ynov.nuitsduport.billetterie.domaine.vente;

public record Jauge(int festivaliers) {

    public static final int CAPACITE = 12_000;
    public static final Jauge VIDE = new Jauge(0);

    public Jauge {
        if (festivaliers < 0) {
            throw new IllegalArgumentException("Une jauge ne peut pas être négative");
        }
        if (festivaliers > CAPACITE) {
            throw new IllegalArgumentException("Au-delà de 12 000 festivaliers par jour, la vente s'arrête");
        }
    }

    public Jauge plusUn() {
        return new Jauge(festivaliers + 1);
    }

    public boolean estAtteinte() {
        return festivaliers == CAPACITE;
    }
}
