package fr.ynov.nuitsduport.billetterie.domaine.billet;

import fr.ynov.nuitsduport.shared.DomainEvent;
import fr.ynov.nuitsduport.shared.FestivalierId;

public record BilletRevendu(BilletId billetId, BilletId nouveauBilletId, FestivalierId nouvelAcheteur, Prix prix)
        implements DomainEvent {
}
