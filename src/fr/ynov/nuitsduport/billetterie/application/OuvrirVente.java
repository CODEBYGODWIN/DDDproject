package fr.ynov.nuitsduport.billetterie.application;

import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteRepository;

import java.util.Objects;

public class OuvrirVente {

    private final VenteRepository ventes;

    public OuvrirVente(VenteRepository ventes) {
        this.ventes = Objects.requireNonNull(ventes);
    }

    public void execute(VenteId venteId) {
        Vente vente = ventes.findById(venteId)
                .orElseThrow(() -> new IllegalArgumentException("Vente introuvable : " + venteId));

        vente.ouvrir();
        ventes.save(vente);
    }
}
