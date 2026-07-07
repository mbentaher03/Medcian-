package connexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * SingletonConnection gérant une connexion unique à la base de données MySQL.
 */
public class SingletonConnection {
    private static Connection con;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/clinique_db", "root", "");
            System.out.println("Driver JDBC chargé avec succès et connexion établie.");
        } catch (ClassNotFoundException e) {
            System.err.println("Erreur de chargement du driver : " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Erreur de connexion à la BD : " + e.getMessage());
        }
    }

    public static Connection getConnection() {
        return con;
    }
}
