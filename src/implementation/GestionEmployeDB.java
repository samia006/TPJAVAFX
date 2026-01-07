package implementation;

import connection.DBConnection;
import models.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestionEmployeDB {

    //------ méthode addEmployee() ------
    public static void addEmployee(Employe e, String type, double value, boolean risk) {
        String sql = "INSERT INTO Employe (nom, age, date_entree, type_employe, valeur, salaire, a_risque) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, e.getNom().replace("L'employé ", "")); // enlève le préfixe pour stocker juste le nom
            stmt.setInt(2, e.getAge());
            stmt.setString(3, e.getDateEntree());
            stmt.setString(4, type);
            stmt.setDouble(5, value);
            stmt.setDouble(6, e.calculerSalaire());
            stmt.setBoolean(7, risk);

            stmt.executeUpdate();
            System.out.println(" Employé ajouté avec succès : " + e.getNom());
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    //------ méthode getAllEmployees() ------
    public static List<Employe> getAllEmployees() {
        List<Employe> employees = new ArrayList<>();
        String sql = "SELECT * FROM Employe";

        try (Statement stmt = DBConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nom = rs.getString("nom");
                int age = rs.getInt("age");
                String dateEntree = rs.getString("date_entree");
                String type = rs.getString("type_employe");
                double value = rs.getDouble("valeur");
                boolean risk = rs.getBoolean("a_risque");

                Employe e = createEmployeFromType(id, nom, age, dateEntree, type, value, risk);
                employees.add(e);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return employees;
    }

    //------ méthode updateEmployee() ------
    public static void updateEmployee(int id, String name, int age, String date, double value, boolean risk) {
        String sql = "UPDATE Employe SET nom=?, age=?, date_entree=?, valeur=?, a_risque=? WHERE id=?";

        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, date);
            stmt.setDouble(4, value);
            stmt.setBoolean(5, risk);
            stmt.setInt(6, id);

            int rows = stmt.executeUpdate();
            if (rows > 0)
                System.out.println(" Employé mis à jour (ID: " + id + ")");
            else
                System.out.println(" Aucun employé trouvé avec ID: " + id);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    //------ méthode deleteEmployee() ------
    public static void deleteEmployee(int id) {
        String sql = "DELETE FROM Employe WHERE id=?";

        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0)
                System.out.println(" Employé supprimé (ID: " + id + ")");
            else
                System.out.println(" Aucun employé trouvé avec ID: " + id);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    //------ méthode getAverageSalary() ------
    public static double getAverageSalary() {
        String sql = "SELECT AVG(salaire) AS moyenne FROM Employe";

        try (Statement stmt = DBConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next())
                return rs.getDouble("moyenne");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return 0.0;
    }

    //------ méthode createEmployeFromType() ------
    private static Employe createEmployeFromType(int id, String nom, int age, String dateEntree, String type, double value, boolean risk) {
        switch (type.toUpperCase()) {
            case "VENDEUR":
                return new Vendeur(id, nom, age, dateEntree, value);
            case "REPRESENTANT":
                return new Representant(id, nom, age, dateEntree, value);
            case "PRODUCTEUR":
                return risk
                        ? new ProdARisque(id, nom, age, dateEntree, (int) value)
                        : new Producteur(id, nom, age, dateEntree, (int) value);
            case "MANUTENTIONNAIRE":
                return risk
                        ? new ManutARisque(id, nom, age, dateEntree, (int) value)
                        : new Manutentionnaire(id, nom, age, dateEntree, (int) value);
            default:
                throw new IllegalArgumentException(" Type d'employé inconnu : " + type);
        }
    }
}
