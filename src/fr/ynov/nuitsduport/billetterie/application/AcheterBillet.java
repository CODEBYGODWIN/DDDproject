package fr.ynov.nuitsduport.billetterie.application;

import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletId;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletRepository;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Prix;
import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteRepository;
import fr.ynov.nuitsduport.shared.FestivalierId;

import java.util.Objects;

public class AcheterBillet {

    private final VenteRepository ventes;
    private final BilletRepository billets;

    public AcheterBillet(VenteRepository ventes, BilletRepository billets) {
        this.ventes = Objects.requireNonNull(ventes);
        this.billets = Objects.requireNonNull(billets);
    }

    public Billet execute(VenteId venteId, FestivalierId acheteur, Prix prix) {
        Objects.requireNonNull(acheteur, "Un billet a un acheteur");
        Objects.requireNonNull(prix, "Un billet a un prix d'achat");

        Vente vente = ventes.findById(venteId)
                .orElseThrow(() -> new IllegalArgumentException("Vente introuvable : " + venteId));

        vente.vendreUnBillet();
        Billet billet = new Billet(BilletId.generate(), acheteur, vente.jour(), prix);

        billets.save(billet);
        ventes.save(vente);
        return billet;
    }
}
