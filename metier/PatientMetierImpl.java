package metier;

import connexion.SingletonConnection;
import entities.Patient;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientMetierImpl implements IPatientMetier {

    @Override
    public boolean create(Patient patient) {
        String sql = "INSERT INTO patient (nom, prenom, cin, telephone, date_naissance) VALUES (?, ?, ?, ?, ?)";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, patient.getNom());
            stmt.setString(2, patient.getPrenom());
            stmt.setString(3, patient.getCin());
            stmt.setString(4, patient.getTelephone());
            stmt.setDate(5, patient.getDateNaissance() != null ? Date.valueOf(patient.getDateNaissance()) : null);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Patient patient) {
        String sql = "UPDATE patient SET nom=?, prenom=?, cin=?, telephone=?, date_naissance=? WHERE id=?";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, patient.getNom());
            stmt.setString(2, patient.getPrenom());
            stmt.setString(3, patient.getCin());
            stmt.setString(4, patient.getTelephone());
            stmt.setDate(5, patient.getDateNaissance() != null ? Date.valueOf(patient.getDateNaissance()) : null);
            stmt.setInt(6, patient.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM patient WHERE id = ?";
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
    public List<Patient> findAll() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patient ORDER BY nom, prenom";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new Patient(
                        rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
                        rs.getString("cin"), rs.getString("telephone"),
                        rs.getDate("date_naissance") != null ? rs.getDate("date_naissance").toLocalDate() : null
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Patient> search(String keyword) {
        List<Patient> result = new ArrayList<>();
        String sql = "SELECT * FROM patient WHERE nom LIKE ? OR prenom LIKE ? OR cin LIKE ? ORDER BY nom, prenom";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            String pattern = "%" + keyword.trim() + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            stmt.setString(3, pattern);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(new Patient(
                            rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
                            rs.getString("cin"), rs.getString("telephone"),
                            rs.getDate("date_naissance") != null ? rs.getDate("date_naissance").toLocalDate() : null
                    ));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return result;
    }
}
