package fr.ynov.nuitsduport.billetterie.domaine.billet;

import java.util.Optional;

public interface BilletRepository {

    Optional<Billet> findById(BilletId id);

    void save(Billet billet);
}
