package util;

import entities.Utilisateur;

/**
  Singleton gérant la session de l'utilisateur connecté.
 */
public class SessionManager {
    private static volatile SessionManager instance;
    private Utilisateur currentUser;

    private SessionManager() {}

    public static SessionManager getInstance() {
        if (instance == null) {
            synchronized (SessionManager.class) {
                if (instance == null) {
                    instance = new SessionManager();
                }
            }
        }
        return instance;
    }

    public void setCurrentUser(Utilisateur user) {
        this.currentUser = user;
    }

    public Utilisateur getCurrentUser() {
        return currentUser;
    }

    public void logout() {
        this.currentUser = null;
        this.selectedPatientForHistory = null;
    }

    private entities.Patient selectedPatientForHistory;

    public void setSelectedPatientForHistory(entities.Patient patient) {
        this.selectedPatientForHistory = patient;
    }

    public entities.Patient getSelectedPatientForHistory() {
        return selectedPatientForHistory;
    }

    private entities.Patient patientToEdit;

    public void setPatientToEdit(entities.Patient patient) {
        this.patientToEdit = patient;
    }

    public entities.Patient getPatientToEdit() {
        return patientToEdit;
    }
}
