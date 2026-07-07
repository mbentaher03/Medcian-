package metier;

import entities.Diagnostic;
import java.util.List;

public interface IDiagnosticMetier {
    boolean create(Diagnostic diag);
    List<Diagnostic> findByPatient(int patientId);
}
