package presentation;

import entities.Diagnostic;
import entities.Patient;
import metier.IDiagnosticMetier;
import metier.DiagnosticMetierImpl;
import util.SessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.util.List;

public class HistoriquePatientController {

    @FXML private Label patientNameLabel;
    @FXML private ListView<Diagnostic> historiqueListView;

    private IDiagnosticMetier diagnosticMetier = new DiagnosticMetierImpl();

    @FXML
    public void initialize() {
        Patient patient = SessionManager.getInstance().getSelectedPatientForHistory();
        if (patient != null) {
            patientNameLabel.setText("Dossier Médical : " + patient.getNom() + " " + patient.getPrenom());
            
            List<Diagnostic> diagnostics = diagnosticMetier.findByPatient(patient.getId());
            historiqueListView.getItems().addAll(diagnostics);
        } else {
            patientNameLabel.setText("Erreur : Aucun patient sélectionné.");
        }
    }
}

