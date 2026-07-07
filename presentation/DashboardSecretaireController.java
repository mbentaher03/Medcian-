package presentation;


import util.NavigationManager;
import util.SessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardSecretaireController {

    @FXML private Label userNameLabel;

    @FXML
    public void initialize() {
        if (SessionManager.getInstance().getCurrentUser() != null) {
            userNameLabel.setText(SessionManager.getInstance().getCurrentUser().getPrenom() + " " +
                                  SessionManager.getInstance().getCurrentUser().getNom());
        }
    }

    @FXML
    private void handleGestionPatients() {
        NavigationManager.openModal("/view/RecherchePatientView.fxml", "Gestion des Patients");
    }

    @FXML
    private void handleRendezVous() {
        NavigationManager.openModal("/view/RendezVousView.fxml", "Gestion des Rendez-vous");
    }

    @FXML
    private void handleDeconnexion() {
        SessionManager.getInstance().logout();
        NavigationManager.switchScene("/view/LoginView.fxml", "Authentification - Clinique Médicale");
    }
}
