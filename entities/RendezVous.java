package entities;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;


public class RendezVous {
    private int id;
    private Patient patient;
    private Medecin medecin;
    private LocalDateTime dateHeure;
    private String statut; 
    
    // Historique des modifications du statut
    private LinkedList<String> historiqueStatut;

    public RendezVous() {
        this.historiqueStatut = new LinkedList<>();
    }

    public RendezVous(int id, Patient patient, Medecin medecin, LocalDateTime dateHeure, String statut) {
        this.id = id;
        this.patient = patient;
        this.medecin = medecin;
        this.dateHeure = dateHeure;
        this.statut = statut;
        this.historiqueStatut = new LinkedList<>();
        ajouterHistorique("Création: " + statut);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Medecin getMedecin() { return medecin; }
    public void setMedecin(Medecin medecin) { this.medecin = medecin; }

    public LocalDateTime getDateHeure() { return dateHeure; }
    public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { 
        this.statut = statut; 
        ajouterHistorique("Nouveau statut: " + statut);
    }

    public void ajouterHistorique(String modification) {
        historiqueStatut.add(modification);
    }

    public List<String> getHistoriqueStatut() {
        return historiqueStatut;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RendezVous that = (RendezVous) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return dateHeure.toLocalTime() + " - " + patient.getNom() + " " + patient.getPrenom() + " (Dr. " + medecin.getNom() + ") - " + statut;
    }
}
