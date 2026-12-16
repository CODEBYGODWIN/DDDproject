package fr.ynov.nuitsduport.billetterie.infrastructure;

import fr.ynov.nuitsduport.billetterie.domaine.billet.Billet;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletId;
import fr.ynov.nuitsduport.billetterie.domaine.billet.BilletRepository;
import fr.ynov.nuitsduport.billetterie.domaine.billet.Prix;
import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.shared.FestivalierId;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class InMemoryBilletRepositoryTest {

    private final BilletRepository repository = new InMemoryBilletRepository();

    @Test
    void sauvegardeEtRetrouveUnBilletParSonIdentifiant() {
        Billet billet = new Billet(
                BilletId.generate(),
                FestivalierId.generate(),
                new JourFestival(LocalDate.of(2027, 7, 10)),
                Prix.euros("49"));

        repository.save(billet);

        assertEquals(Optional.of(billet), repository.findById(billet.id()));
    }

    @Test
    void retourneUnOptionalVidePourUnIdentifiantInconnu() {
        assertEquals(Optional.empty(), repository.findById(BilletId.generate()));
    }

    @Test
    void remplaceLeBilletSauvegardeAvecLeMemeIdentifiant() {
        BilletId id = BilletId.generate();
        Billet original = billet(id);
        Billet remplace = billet(id);

        repository.save(original);
        repository.save(remplace);

        assertSame(remplace, repository.findById(id).orElseThrow());
    }

    private Billet billet(BilletId id) {
        return new Billet(
                id,
                FestivalierId.generate(),
                new JourFestival(LocalDate.of(2027, 7, 10)),
                Prix.euros("49"));
    }
}
