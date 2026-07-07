package presentation;

import entities.Diagnostic;
import entities.Medecin;
import entities.Patient;
import entities.RendezVous;
import metier.IDiagnosticMetier;
import metier.DiagnosticMetierImpl;
import metier.IMedecinMetier;
import metier.MedecinMetierImpl;
import metier.IRendezVousMetier;
import metier.RendezVousMetierImpl;
import util.NavigationManager;
import util.SessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class DashboardMedecinController {

    @FXML private ListView<RendezVous> rdvListView;
    @FXML private Label patientInfoLabel;
    @FXML private TextArea descriptionArea;
    @FXML private TextArea traitementArea;
    @FXML private Button saveDiagButton;

    private Medecin currentMedecin;
    private RendezVous selectedRdv;

    private IMedecinMetier medecinMetier = new MedecinMetierImpl();
    private IRendezVousMetier rendezVousMetier = new RendezVousMetierImpl();
    private IDiagnosticMetier diagnosticMetier = new DiagnosticMetierImpl();

    @FXML
    public void initialize() {
        entities.Utilisateur currentUser = SessionManager.getInstance().getCurrentUser();
        
        currentMedecin = medecinMetier.findById(currentUser.getId());

        loadRdvDuJour();

        // Binding: disable save if areas are empty
        saveDiagButton.disableProperty().bind(
            descriptionArea.textProperty().isEmpty()
            .or(traitementArea.textProperty().isEmpty())
        );

        rdvListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedRdv = newVal;
                patientInfoLabel.setText("Patient : " + newVal.getPatient().getNom() + " " + newVal.getPatient().getPrenom() +
                        " | Date : " + newVal.getDateHeure());
            }
        });
    }

    private void loadRdvDuJour() {
        rdvListView.getItems().clear();
        if (currentMedecin == null) return;
        
        List<RendezVous> allRdvs = rendezVousMetier.findByDate(LocalDate.now());
        for (RendezVous rdv : allRdvs) {
            if (rdv.getMedecin().getId() == currentMedecin.getId() && "PLANIFIE".equals(rdv.getStatut())) {
                rdvListView.getItems().add(rdv);
            }
        }
    }

    @FXML
    private void handleSaveDiagnostic() {
        if (selectedRdv == null) {
            showAlert("Erreur", "Veuillez sélectionner un rendez-vous.", Alert.AlertType.ERROR);
            return;
        }

        Diagnostic diag = new Diagnostic(0, selectedRdv.getPatient(), currentMedecin, LocalDateTime.now(), descriptionArea.getText(), traitementArea.getText());

        if (diagnosticMetier.create(diag)) {
            showAlert("Succès", "Diagnostic enregistré.", Alert.AlertType.INFORMATION);
            descriptionArea.clear();
            traitementArea.clear();
        } else {
            showAlert("Erreur", "Échec de l'enregistrement.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleViewHistorique() {
        if (selectedRdv == null) {
            showAlert("Attention", "Veuillez d'abord sélectionner un rendez-vous (patient).", Alert.AlertType.WARNING);
            return;
        }
        SessionManager.getInstance().setSelectedPatientForHistory(selectedRdv.getPatient());
        NavigationManager.openModal("/view/HistoriquePatientView.fxml", "Historique Patient - " + selectedRdv.getPatient().getNom());
    }

    @FXML
    private void handleDeconnexion() {
        SessionManager.getInstance().logout();
        NavigationManager.switchScene("/view/LoginView.fxml", "Authentification - Clinique Médicale");
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
