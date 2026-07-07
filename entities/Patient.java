package entities;

import java.time.LocalDate;
import java.util.Objects;

public class Patient implements Comparable<Patient> {
    private int id;
    private String nom;
    private String prenom;
    private String cin;
    private String telephone;
    private LocalDate dateNaissance;

    public Patient() {}

    public Patient(int id, String nom, String prenom, String cin, String telephone, LocalDate dateNaissance) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.cin = cin;
        this.telephone = telephone;
        this.dateNaissance = dateNaissance;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    @Override
    public int compareTo(Patient autre) {
        int comparaisonNom = this.nom.compareToIgnoreCase(autre.nom);
        if (comparaisonNom == 0) {
            return this.prenom.compareToIgnoreCase(autre.prenom);
        }
        return comparaisonNom;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return id == patient.id && Objects.equals(cin, patient.cin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cin);
    }
    
    @Override
    public String toString() {
        return nom + " " + prenom + " (" + cin + ")";
    }
}
