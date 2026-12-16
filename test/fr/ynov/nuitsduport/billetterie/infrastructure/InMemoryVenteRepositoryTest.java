package fr.ynov.nuitsduport.billetterie.infrastructure;

import fr.ynov.nuitsduport.billetterie.domaine.jour.JourFestival;
import fr.ynov.nuitsduport.billetterie.domaine.vente.Vente;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteId;
import fr.ynov.nuitsduport.billetterie.domaine.vente.VenteRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class InMemoryVenteRepositoryTest {

    private final VenteRepository repository = new InMemoryVenteRepository();

    @Test
    void sauvegardeEtRetrouveUneVenteParSonIdentifiant() {
        Vente vente = new Vente(
                VenteId.generate(),
                new JourFestival(LocalDate.of(2027, 7, 10)));

        repository.save(vente);

        assertEquals(Optional.of(vente), repository.findById(vente.id()));
    }

    @Test
    void retourneUnOptionalVidePourUnIdentifiantInconnu() {
        assertEquals(Optional.empty(), repository.findById(VenteId.generate()));
    }

    @Test
    void remplaceLaVenteSauvegardeeAvecLeMemeIdentifiant() {
        VenteId id = VenteId.generate();
        Vente originale = vente(id);
        Vente remplacee = vente(id);

        repository.save(originale);
        repository.save(remplacee);

        assertSame(remplacee, repository.findById(id).orElseThrow());
    }

    private Vente vente(VenteId id) {
        return new Vente(id, new JourFestival(LocalDate.of(2027, 7, 10)));
    }
}
