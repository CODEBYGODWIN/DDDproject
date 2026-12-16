package fr.ynov.nuitsduport.billetterie.infrastructure;

import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletId;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryBilletRepository implements BilletRepository {

    private final Map<BilletId, Billet> billets = new HashMap<>();

    @Override
    public Optional<Billet> findById(BilletId id) {
        return Optional.ofNullable(billets.get(id));
    }

    @Override
    public void save(Billet billet) {
        billets.put(billet.id(), billet);
    }
}