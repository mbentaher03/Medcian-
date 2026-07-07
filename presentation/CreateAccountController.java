package presentation;

import entities.Medecin;
import metier.IMedecinMetier;
import metier.MedecinMetierImpl;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CreateAccountController {

    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField specialiteField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button createButton;

    private IMedecinMetier medecinMetier = new MedecinMetierImpl();

    @FXML
    public void initialize() {
        createButton.disableProperty().bind(
            nomField.textProperty().isEmpty()
            .or(prenomField.textProperty().isEmpty())
            .or(specialiteField.textProperty().isEmpty())
            .or(emailField.textProperty().isEmpty())
            .or(passwordField.textProperty().isEmpty())
        );
    }

    @FXML
    private void handleCreateAccount() {
        Medecin m = new Medecin();
        m.setNom(nomField.getText());
        m.setPrenom(prenomField.getText());
        m.setSpecialite(specialiteField.getText());
        m.setEmail(emailField.getText());
        m.setMotDePasse(passwordField.getText()); // Normalement on devrait hacher

        if (medecinMetier.create(m)) {
            showAlert("Succès", "Compte médecin créé !", Alert.AlertType.INFORMATION);
            closeWindow();
        } else {
            showAlert("Erreur", "La création a échoué. Email peut-être déjà utilisé.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleAnnuler() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) createButton.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}

