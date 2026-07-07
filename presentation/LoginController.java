package presentation;

import entities.Utilisateur;
import metier.IUtilisateurMetier;
import metier.UtilisateurMetierImpl;

import util.NavigationManager;
import util.SessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.Optional;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;

    private IUtilisateurMetier utilisateurMetier = new UtilisateurMetierImpl();

    @FXML
    public void initialize() {
        // Désactivation du bouton si champs vides
        loginButton.disableProperty().bind(
            emailField.textProperty().isEmpty()
            .or(passwordField.textProperty().isEmpty())
        );
    }

    @FXML
    private void handleLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        Optional<Utilisateur> optUser = utilisateurMetier.login(email, password);

        if (optUser.isPresent()) {
            Utilisateur user = optUser.get();
            SessionManager.getInstance().setCurrentUser(user);

            if ("SECRETAIRE".equals(user.getRole())) {
                NavigationManager.switchScene("/view/DashboardSecretaire.fxml", "Tableau de Bord - Secrétaire");
            } else if ("MEDECIN".equals(user.getRole())) {
                NavigationManager.switchScene("/view/DashboardMedecin.fxml", "Tableau de Bord - Médecin");
            }
        } else {
            showAlert("Erreur d'authentification", "Email ou mot de passe incorrect.", Alert.AlertType.ERROR);
        }
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    private void handleOpenCreateAccount() {
        NavigationManager.openModal("/view/CreateAccountView.fxml", "Création de compte Médecin");
    }
}
