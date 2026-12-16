package fr.ynov.nuitsduport.billetterie.domaine.vente;

import java.util.Optional;

public interface VenteRepository {

    Optional<Vente> findById(VenteId id);

    void save(Vente vente);
}
