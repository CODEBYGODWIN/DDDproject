package fr.ynov.nuitsduport.staff.domaine.Artiste;

public class Artiste {
    private  ArtisteId id;
    private  String name;

    public Artiste(ArtisteId id, String name) {
        this.id = id;
        this.name = name;
    }

    public ArtisteId id() {
        return id;
    }

    public String name() {
        return name;
    }

    
}
