package metier;

import connexion.SingletonConnection;
import entities.Medecin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MedecinMetierImpl implements IMedecinMetier {

    @Override
    public boolean create(Medecin medecin) {
        boolean success = false;
        String sqlUser = "INSERT INTO utilisateur (nom, prenom, email, mot_de_passe, role) VALUES (?, ?, ?, ?, 'MEDECIN')";
        String sqlMedecin = "INSERT INTO medecin (id, specialite) VALUES (?, ?)";
        
        Connection conn = SingletonConnection.getConnection();
        try {
            conn.setAutoCommit(false);
            
            int userId = -1;
            try (PreparedStatement stmtUser = conn.prepareStatement(sqlUser, Statement.RETURN_GENERATED_KEYS)) {
                stmtUser.setString(1, medecin.getNom());
                stmtUser.setString(2, medecin.getPrenom());
                stmtUser.setString(3, medecin.getEmail());
                stmtUser.setString(4, medecin.getMotDePasse());
                stmtUser.executeUpdate();
                
                try (ResultSet rs = stmtUser.getGeneratedKeys()) {
                    if (rs.next()) {
                        userId = rs.getInt(1);
                    }
                }
            }
            
            if (userId != -1) {
                try (PreparedStatement stmtMed = conn.prepareStatement(sqlMedecin)) {
                    stmtMed.setInt(1, userId);
                    stmtMed.setString(2, medecin.getSpecialite());
                    stmtMed.executeUpdate();
                }
                conn.commit();
                success = true;
            } else {
                conn.rollback();
            }
        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
        } finally {
            try { conn.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
        }
        return success;
    }

    @Override
    public List<Medecin> findAll() {
        List<Medecin> medecins = new ArrayList<>();
        String sql = "SELECT u.id, u.nom, u.prenom, u.email, u.mot_de_passe, m.specialite " +
                     "FROM utilisateur u JOIN medecin m ON u.id = m.id";
                     
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                medecins.add(new Medecin(
                        rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
                        rs.getString("email"), rs.getString("mot_de_passe"),
                        rs.getString("specialite")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return medecins;
    }

    @Override
    public Medecin findById(int id) {
        String sql = "SELECT u.id, u.nom, u.prenom, u.email, u.mot_de_passe, m.specialite " +
                     "FROM utilisateur u JOIN medecin m ON u.id = m.id WHERE u.id = ?";
        Connection conn = SingletonConnection.getConnection();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Medecin(
                            rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
                            rs.getString("email"), rs.getString("mot_de_passe"),
                            rs.getString("specialite")
                    );
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
