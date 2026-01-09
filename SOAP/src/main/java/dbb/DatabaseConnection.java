package dbb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/soapdb"
        + "?useSSL=false"
        + "&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    // Méthode pour obtenir une connexion à la base de données
    public static Connection getConnection() throws SQLException {
        Connection connection = null;
        try {
            // Tentative de connexion à la base de données
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion à la base de données réussie !");
        } catch (SQLException e) {
            System.err.println("Erreur lors de la connexion à la base de données : " + e.getMessage());
            throw e;  // Relancer l'exception pour la gestion externe
        }
        return connection;
    }

    // Méthode pour tester la connexion
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            // Test de la connexion (la ressource est automatiquement fermée grâce à try-with-resources)
            if (conn != null) {
                System.out.println("Connexion réussie à la base de données.");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la connexion ou de l'utilisation de la base de données : " + e.getMessage());
        }
    }
}
