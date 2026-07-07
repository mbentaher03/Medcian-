package presentation;
import entities.Patient;
import metier.IPatientMetier;
import metier.PatientMetierImpl;

import util.FileExporter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.List;

public class RecherchePatientController {

    @FXML private TextField searchField;
    @FXML private TableView<Patient> patientTable;

    private IPatientMetier patientMetier = new PatientMetierImpl();
    private ObservableList<Patient> patientList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        loadAllPatients();
    }

    private void loadAllPatients() {
        List<Patient> list = patientMetier.findAll();
        patientList.setAll(list);
        patientTable.setItems(patientList);
    }

    @FXML
    private void handleSearchKey() {
        String keyword = searchField.getText();
        if (keyword == null || keyword.trim().isEmpty()) {
            loadAllPatients();
        } else {
            List<Patient> result = patientMetier.search(keyword.trim());
            patientList.setAll(result);
        }
    }

    @FXML
    private void handleSupprimer() {
        Patient selected = patientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un patient.", Alert.AlertType.WARNING);
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmation de suppression");
        confirm.setHeaderText("Supprimer " + selected.getNom() + " " + selected.getPrenom() + " ?");
        confirm.setContentText("Cette action est irréversible (tous les RDV associés seront supprimés).");

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            if (patientMetier.delete(selected.getId())) {
                patientList.remove(selected);
                showAlert("Succès", "Patient supprimé.", Alert.AlertType.INFORMATION);
            } else {
                showAlert("Erreur", "La suppression a échoué.", Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void handleEditer() {
        Patient selected = patientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un patient à modifier.", Alert.AlertType.WARNING);
            return;
        }
        
        util.SessionManager.getInstance().setPatientToEdit(selected);
        util.NavigationManager.openModal("/view/PatientFormView.fxml", "Modifier Patient - " + selected.getNom());
        util.SessionManager.getInstance().setPatientToEdit(null); // Clean up
        loadAllPatients(); // Refresh after edit
    }

    @FXML
    private void handleNouveauPatient() {
        util.NavigationManager.openModal("/view/PatientFormView.fxml", "Nouveau Patient");
        loadAllPatients(); // Refresh after adding
    }

    @FXML
    private void handleExportCSV() {
        try {
            // Define export directory and ensure it exists
            String exportDir = System.getProperty("user.home") + "/Desktop/CliniqueExports/";
            java.nio.file.Path exportPath = java.nio.file.Paths.get(exportDir);
            if (!java.nio.file.Files.exists(exportPath)) {
                java.nio.file.Files.createDirectories(exportPath);
            }

            // Build file path with timestamp
            String path = exportDir + "patients_" + System.currentTimeMillis() + ".csv";

            // Guard against null or empty list
            if (patientList == null || patientList.isEmpty()) {
                showAlert("Avertissement", "Aucun patient à exporter.", Alert.AlertType.WARNING);
                return;
            }

            // Perform export
            FileExporter.exportPatientCSV(patientList, path);
            showAlert("Succès", "Exportation réussie !\nLe fichier se trouve dans le dossier :\n" + exportDir, Alert.AlertType.INFORMATION);
        } catch (IOException e) {
            showAlert("Erreur IO", "Erreur lors de l'export: " + e.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception e) {
            showAlert("Erreur", "Une erreur inattendue est survenue: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
