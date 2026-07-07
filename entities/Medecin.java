package entities;

import java.util.Objects;

public class Medecin extends Utilisateur {
    private String specialite;

    public Medecin() {
        super();
        this.role = "MEDECIN";
    }

    public Medecin(int id, String nom, String prenom, String email, String motDePasse, String specialite) {
        super(id, nom, prenom, email, motDePasse, "MEDECIN");
        this.specialite = specialite;
    }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Medecin medecin = (Medecin) o;
        return Objects.equals(specialite, medecin.specialite);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), specialite);
    }
    
    @Override
    public String toString() {
        return "Dr. " + nom + " " + prenom + " (" + specialite + ")";
    }
}
