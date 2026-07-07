package metier;

import connexion.SingletonConnection;
import entities.Medecin;
import entities.Patient;
import entities.RendezVous;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RendezVousMetierImpl implements IRendezVousMetier {

    @Override
    public boolean create(RendezVous rdv) {
        String sql = "INSERT INTO rendez_vous (patient_id, medecin_id, date_heure, statut) VALUES (?, ?, ?, ?)";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, rdv.getPatient().getId());
            stmt.setInt(2, rdv.getMedecin().getId());
            stmt.setTimestamp(3, Timestamp.valueOf(rdv.getDateHeure()));
            stmt.setString(4, rdv.getStatut());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean annuler(int id) {
        String sql = "UPDATE rendez_vous SET statut = 'ANNULE' WHERE id = ?";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<RendezVous> findByDate(LocalDate date) {
        List<RendezVous> list = new ArrayList<>();
        String sql = "SELECT r.id, r.patient_id, r.medecin_id, r.date_heure, r.statut, " +
                     "p.nom as p_nom, p.prenom as p_prenom, p.cin, p.telephone, p.date_naissance, " +
                     "u.nom as m_nom, u.prenom as m_prenom, u.email, u.mot_de_passe, m.specialite " +
                     "FROM rendez_vous r " +
                     "JOIN patient p ON r.patient_id = p.id " +
                     "JOIN medecin m ON r.medecin_id = m.id " +
                     "JOIN utilisateur u ON m.id = u.id " +
                     "WHERE DATE(r.date_heure) = ?";
                     
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(date));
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
                    list.add(new RendezVous(
                            rs.getInt("id"), p, m,
                            rs.getTimestamp("date_heure").toLocalDateTime(), rs.getString("statut")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
