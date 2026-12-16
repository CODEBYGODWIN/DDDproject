package fr.ynov.nuitsduport.billetterie.domaine.billet;

import java.math.BigDecimal;
import java.util.Objects;

public record Prix(BigDecimal euros) {

    public Prix {
        Objects.requireNonNull(euros, "Un prix a un montant");
        if (euros.signum() < 0) {
            throw new IllegalArgumentException("Un prix ne peut pas être négatif");
        }
    }

    public static Prix euros(String montant) {
        return new Prix(new BigDecimal(montant));
    }

    public boolean depasse(Prix autre) {
        return euros.compareTo(autre.euros) > 0;
    }
}
