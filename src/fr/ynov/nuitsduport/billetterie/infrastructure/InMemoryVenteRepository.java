package fr.ynov.nuitsduport.billetterie.infrastructure;

import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryVenteRepository implements VenteRepository {

    private final Map<VenteId, Vente> ventes = new HashMap<>();

    @Override
    public Optional<Vente> findById(VenteId id) {
        return Optional.ofNullable(ventes.get(id));
    }

    @Override
    public void save(Vente vente) {
        ventes.put(vente.id(), vente);
    }
}
