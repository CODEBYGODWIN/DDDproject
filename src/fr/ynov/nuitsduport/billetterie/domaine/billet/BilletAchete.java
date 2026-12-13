package fr.ynov.nuitsduport.billetterie.domaine.billet;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.shared.DomainEvent;
import fr.ynov.nuitsduport.shared.FestivalierId;

public record BilletAchete(BilletId billetId, FestivalierId acheteur, JourFestival jour, Prix prix)
        implements DomainEvent {
}
