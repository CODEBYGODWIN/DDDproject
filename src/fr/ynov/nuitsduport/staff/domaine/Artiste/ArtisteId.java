package fr.ynov.nuitsduport.staff.domaine.Artiste;

import java.util.Objects;
import java.util.UUID;


public class ArtisteId {


    public ArtisteId(UUID value) {
        Objects.requireNonNull(value);
    }

    public static ArtisteId generate() {
        return new ArtisteId(UUID.randomUUID());
    }

}

 

