package dao;

import dbb.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Dao {

    // Vérifie si le numéro de carte existe dans la base de données
    public boolean cardExists(String cardNumber) {
        String sql = "SELECT * FROM card WHERE number = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cardNumber);

            try (ResultSet rs = ps.executeQuery()) {
                // Retourne true si la carte existe
                boolean exists = rs.next();
                System.out.println("Carte trouvée dans la base de données : " + exists);  // Log pour voir si la carte existe

                return exists;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Insère un numéro de carte dans la base de données
    public boolean insertCard(String cardNumber) {
        // Vérifie si la carte existe déjà
        if (cardExists(cardNumber)) {
            System.out.println("La carte existe déjà dans la base de données.");
            return false; // Retourne false si la carte existe déjà
        }

        // Requête SQL pour insérer un numéro de carte
        String sql = "INSERT INTO card (number) VALUES (?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Paramétrage de la requête avec le numéro de carte
            ps.setString(1, cardNumber);

            // Exécution de la requête d'insertion
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Carte insérée avec succès : " + cardNumber);
                return true;  // Retourne true si l'insertion a réussi
            } else {
                System.out.println("L'insertion de la carte a échoué.");
                return false;  // Retourne false si l'insertion a échoué
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;  // Retourne false en cas d'exception
        }
    }
}
