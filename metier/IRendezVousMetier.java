package metier;

import entities.RendezVous;
import java.time.LocalDate;
import java.util.List;

public interface IRendezVousMetier {
    boolean create(RendezVous rdv);
    boolean annuler(int id);
    List<RendezVous> findByDate(LocalDate date);
}
