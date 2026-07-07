package metier;

import entities.Patient;
import java.util.List;

public interface IPatientMetier {
    boolean create(Patient patient);
    boolean update(Patient patient);
    boolean delete(int id);
    List<Patient> findAll();
    List<Patient> search(String keyword);
}
