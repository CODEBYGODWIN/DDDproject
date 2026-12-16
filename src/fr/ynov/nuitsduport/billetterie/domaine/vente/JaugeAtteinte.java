package fr.ynov.nuitsduport.billetterie.domaine.vente;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.shared.DomainEvent;

public record JaugeAtteinte(VenteId venteId, JourFestival jour) implements DomainEvent {
}
