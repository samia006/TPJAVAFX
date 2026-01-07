package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection con;

    public static Connection getConnection() {
        if (con == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/gestion_ocp";
                con = DriverManager.getConnection(url, "root", ""); // adapte le mot de passe si besoin
                System.out.println(" Connexion reussie à MySQL !");
            } catch (SQLException ex) {
                System.out.println(" Erreur de connexion : " + ex.getMessage());
            }
        }
        return con;
    }
}
