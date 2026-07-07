package presentation;

import entities.Patient;
import metier.IPatientMetier;
import metier.PatientMetierImpl;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PatientFormController {

    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField cinField;
    @FXML private TextField telephoneField;
    @FXML private DatePicker dateNaissancePicker;
    @FXML private Button saveButton;

    private IPatientMetier patientMetier = new PatientMetierImpl();
    private Patient patientToEdit;

    @FXML
    public void initialize() {
        // Validation basique et binding
        saveButton.disableProperty().bind(
            nomField.textProperty().isEmpty()
            .or(prenomField.textProperty().isEmpty())
            .or(cinField.textProperty().isEmpty())
            .or(dateNaissancePicker.valueProperty().isNull())
        );

        patientToEdit = util.SessionManager.getInstance().getPatientToEdit();
        if (patientToEdit != null) {
            nomField.setText(patientToEdit.getNom());
            prenomField.setText(patientToEdit.getPrenom());
            cinField.setText(patientToEdit.getCin());
            telephoneField.setText(patientToEdit.getTelephone());
            dateNaissancePicker.setValue(patientToEdit.getDateNaissance());
            saveButton.setText("Mettre à jour");
        }
    }

    @FXML
    private void handleEnregistrer() {
        Patient patient = (patientToEdit != null) ? patientToEdit : new Patient();
        patient.setNom(nomField.getText());
        patient.setPrenom(prenomField.getText());
        patient.setCin(cinField.getText());
        patient.setTelephone(telephoneField.getText());
        patient.setDateNaissance(dateNaissancePicker.getValue());

        if (patientToEdit != null) {
            if (patientMetier.update(patient)) {
                showAlert("Succès", "Le patient a été mis à jour avec succès.", Alert.AlertType.INFORMATION);
                closeWindow();
            } else {
                showAlert("Erreur", "Une erreur est survenue lors de la mise à jour.", Alert.AlertType.ERROR);
            }
        } else {
            if (patientMetier.create(patient)) {
                showAlert("Succès", "Le patient a été ajouté avec succès.", Alert.AlertType.INFORMATION);
                closeWindow();
            } else {
                showAlert("Erreur", "Une erreur est survenue lors de l'ajout.", Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void handleAnnuler() {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) saveButton.getScene().getWindow();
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

