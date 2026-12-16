package fr.ynov.nuitsduport.billetterie.domaine.jour;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public record JourFestival(LocalDate date) {

    public JourFestival {
        Objects.requireNonNull(date, "Un jour de festival a une date");
    }

    public LocalDateTime debut() {
        return date.atStartOfDay();
    }
}
