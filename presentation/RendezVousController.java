package presentation;

import entities.Medecin;
import entities.Patient;
import entities.RendezVous;
import metier.IPatientMetier;
import metier.PatientMetierImpl;
import metier.IMedecinMetier;
import metier.MedecinMetierImpl;
import metier.IRendezVousMetier;
import metier.RendezVousMetierImpl;

import util.FileExporter;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class RendezVousController {

    @FXML private ComboBox<Patient> patientCombo;
    @FXML private ComboBox<Medecin> medecinCombo;
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> heureCombo;
    @FXML private Button prendreRdvButton;
    @FXML private ListView<RendezVous> rdvListView;

    private IPatientMetier patientMetier = new PatientMetierImpl();
    private IMedecinMetier medecinMetier = new MedecinMetierImpl();
    private IRendezVousMetier rendezVousMetier = new RendezVousMetierImpl();

    @FXML
    public void initialize() {
        // Load Patients
        patientCombo.getItems().addAll(patientMetier.findAll());

        // Load Medecins
        medecinCombo.getItems().addAll(medecinMetier.findAll());
        
        // Remplir les heures disponibles (ex: 8h - 18h)
        for (int i = 8; i <= 18; i++) {
            heureCombo.getItems().add(String.format("%02d:00", i));
            heureCombo.getItems().add(String.format("%02d:30", i));
        }

        // Binding validation
        prendreRdvButton.disableProperty().bind(
            patientCombo.valueProperty().isNull()
            .or(medecinCombo.valueProperty().isNull())
            .or(datePicker.valueProperty().isNull())
            .or(heureCombo.valueProperty().isNull())
        );

        loadRdvDuJour();
    }

    private void loadRdvDuJour() {
        rdvListView.getItems().clear();
        List<RendezVous> list = rendezVousMetier.findByDate(LocalDate.now());
        rdvListView.getItems().addAll(list);
    }

    @FXML
    private void handlePrendreRdv() {
        Patient patient = patientCombo.getValue();
        Medecin medecin = medecinCombo.getValue();
        LocalDate date = datePicker.getValue();
        LocalTime time = LocalTime.parse(heureCombo.getValue());

        RendezVous rdv = new RendezVous(0, patient, medecin, LocalDateTime.of(date, time), "PLANIFIE");

        if (rendezVousMetier.create(rdv)) {
            showAlert("Succès", "Rendez-vous planifié.", Alert.AlertType.INFORMATION);
            loadRdvDuJour();
            patientCombo.getSelectionModel().clearSelection();
            medecinCombo.getSelectionModel().clearSelection();
            datePicker.setValue(null);
            heureCombo.getSelectionModel().clearSelection();
        } else {
            showAlert("Erreur", "La planification a échoué.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleAnnulerRdv() {
        RendezVous selected = rdvListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un rendez-vous.", Alert.AlertType.WARNING);
            return;
        }

        if (rendezVousMetier.annuler(selected.getId())) {
            showAlert("Succès", "Rendez-vous annulé.", Alert.AlertType.INFORMATION);
            loadRdvDuJour();
        } else {
            showAlert("Erreur", "L'annulation a échoué.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleGenererRecu() {
        RendezVous selected = rdvListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Attention", "Veuillez sélectionner un rendez-vous.", Alert.AlertType.WARNING);
            return;
        }

        try {
            String path = System.getProperty("user.home") + "/Desktop/CliniqueExports/" + "recu_" + selected.getId() + ".txt";
            FileExporter.genererRecuTXT(selected, path);
            showAlert("Succès", "Reçu généré dans :\n" + path, Alert.AlertType.INFORMATION);
        } catch (IOException e) {
            showAlert("Erreur IO", "Erreur lors de la génération: " + e.getMessage(), Alert.AlertType.ERROR);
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

