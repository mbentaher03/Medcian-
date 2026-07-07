package metier;

import connexion.SingletonConnection;
import entities.Diagnostic;
import entities.Medecin;
import entities.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class DiagnosticMetierImpl implements IDiagnosticMetier {

    @Override
    public boolean create(Diagnostic diag) {
        String sql = "INSERT INTO diagnostic (patient_id, medecin_id, date_diagnostic, description, traitement) VALUES (?, ?, ?, ?, ?)";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, diag.getPatient().getId());
            stmt.setInt(2, diag.getMedecin().getId());
            stmt.setTimestamp(3, Timestamp.valueOf(diag.getDateDiagnostic()));
            stmt.setString(4, diag.getDescription());
            stmt.setString(5, diag.getTraitement());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Diagnostic> findByPatient(int patientId) {
        List<Diagnostic> diagnostics = new ArrayList<>();
        String sql = "SELECT d.id, d.patient_id, d.medecin_id, d.date_diagnostic, d.description, d.traitement, " +
                     "p.nom as p_nom, p.prenom as p_prenom, p.cin, p.telephone, p.date_naissance, " +
                     "u.nom as m_nom, u.prenom as m_prenom, u.email, u.mot_de_passe, m.specialite " +
                     "FROM diagnostic d " +
                     "JOIN patient p ON d.patient_id = p.id " +
                     "JOIN medecin m ON d.medecin_id = m.id " +
                     "JOIN utilisateur u ON m.id = u.id " +
                     "WHERE d.patient_id = ? ORDER BY d.date_diagnostic DESC";
                     
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, patientId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Patient p = new Patient(
                            rs.getInt("patient_id"), rs.getString("p_nom"), rs.getString("p_prenom"),
                            rs.getString("cin"), rs.getString("telephone"),
                            rs.getDate("date_naissance") != null ? rs.getDate("date_naissance").toLocalDate() : null
                    );
                    Medecin m = new Medecin(
                            rs.getInt("medecin_id"), rs.getString("m_nom"), rs.getString("m_prenom"),
                            rs.getString("email"), rs.getString("mot_de_passe"), rs.getString("specialite")
                    );
                    diagnostics.add(new Diagnostic(
                            rs.getInt("id"), p, m,
                            rs.getTimestamp("date_diagnostic").toLocalDateTime(),
                            rs.getString("description"), rs.getString("traitement")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return diagnostics;
    }
}
