package entities;

import java.time.LocalDateTime;
import java.util.Objects;

public class Diagnostic {
    private int id;
    private Patient patient;
    private Medecin medecin;
    private LocalDateTime dateDiagnostic;
    private String description;
    private String traitement;

    public Diagnostic() {}

    public Diagnostic(int id, Patient patient, Medecin medecin, LocalDateTime dateDiagnostic, String description, String traitement) {
        this.id = id;
        this.patient = patient;
        this.medecin = medecin;
        this.dateDiagnostic = dateDiagnostic;
        this.description = description;
        this.traitement = traitement;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Medecin getMedecin() { return medecin; }
    public void setMedecin(Medecin medecin) { this.medecin = medecin; }

    public LocalDateTime getDateDiagnostic() { return dateDiagnostic; }
    public void setDateDiagnostic(LocalDateTime dateDiagnostic) { this.dateDiagnostic = dateDiagnostic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTraitement() { return traitement; }
    public void setTraitement(String traitement) { this.traitement = traitement; }

    @Override
    public String toString() {
        return dateDiagnostic.toLocalDate() + " - " + description + " (Dr. " + medecin.getNom() + ")\nTraitement: " + traitement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Diagnostic that = (Diagnostic) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
