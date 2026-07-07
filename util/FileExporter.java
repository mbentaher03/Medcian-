package util;

import entities.Patient;
import entities.RendezVous;

import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Utilitaire pour l'exportation de données vers des fichiers.
 */
public class FileExporter {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    /**
     * Exporte la liste des patients au format CSV.
     * @param patients Liste de patients
     * @param path Chemin du fichier
     * @throws IOException En cas d'erreur d'écriture
     */
    public static void exportPatientCSV(List<Patient> patients, String path) throws IOException {
        File file = new File(path);
        // Créer le dossier s'il n'existe pas
        file.getParentFile().mkdirs();

        boolean fileExists = file.exists();
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) { // false pour overwrite
            // En-tête
            writer.write("ID;Nom;Prenom;CIN;Telephone;DateNaissance\n");
            
            for (Patient p : patients) {
                String line = String.format("%d;%s;%s;%s;%s;%s\n", 
                        p.getId(), p.getNom(), p.getPrenom(), p.getCin(), p.getTelephone(), 
                        p.getDateNaissance() != null ? p.getDateNaissance().toString() : "");
                writer.write(line);
            }
        }
    }

    /**
     * Génère un reçu au format TXT pour un rendez-vous.
     * @param rdv Le rendez-vous
     * @param path Le chemin du fichier
     * @throws IOException En cas d'erreur d'écriture
     */
    public static void genererRecuTXT(RendezVous rdv, String path) throws IOException {
        File file = new File(path);
        file.getParentFile().mkdirs();

        // Vérification avec BufferedReader si on veut éviter les doublons par exemple,
        // ici on va simplement écrire le reçu.
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("==============================================\n");
            writer.write("              CLINIQUE MEDICALE               \n");
            writer.write("==============================================\n\n");
            
            writer.write("REÇU DE RENDEZ-VOUS\n");
            writer.write("Statut: " + rdv.getStatut() + "\n\n");
            
            writer.write("Patient: " + rdv.getPatient().getNom() + " " + rdv.getPatient().getPrenom() + "\n");
            writer.write("CIN: " + rdv.getPatient().getCin() + "\n\n");
            
            writer.write("Médecin: " + rdv.getMedecin().getNom() + " " + rdv.getMedecin().getPrenom() + "\n");
            writer.write("Spécialité: " + rdv.getMedecin().getSpecialite() + "\n\n");
            
            writer.write("Date et Heure: " + rdv.getDateHeure().format(formatter) + "\n");
            writer.write("==============================================\n");
        }
    }
}
