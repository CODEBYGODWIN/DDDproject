package fr.ynov.nuitsduport.billetterie.application;

import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletId;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletRepository;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Prix;
import fr.ynov.nuitsduport.shared.FestivalierId;

import java.time.LocalDateTime;
import java.util.Objects;

public class RevendreBillet {

    private final BilletRepository billets;

    public RevendreBillet(BilletRepository billets) {
        this.billets = Objects.requireNonNull(billets);
    }

    public Billet execute(BilletId billetId, FestivalierId nouvelAcheteur, Prix prix, LocalDateTime le) {
        Billet billet = billets.findById(billetId)
                .orElseThrow(() -> new IllegalArgumentException("Billet introuvable : " + billetId));

        Billet nouveau = billet.revendre(nouvelAcheteur, prix, le);

        billets.save(billet);
        billets.save(nouveau);
        return nouveau;
    }
}
