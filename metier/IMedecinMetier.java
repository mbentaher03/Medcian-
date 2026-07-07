package metier;

import entities.Medecin;
import java.util.List;

public interface IMedecinMetier {
    boolean create(Medecin medecin);
    List<Medecin> findAll();
    Medecin findById(int id);
}
