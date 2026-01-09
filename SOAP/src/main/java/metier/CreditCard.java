package metier;

import dao.Dao;

public class CreditCard {

    private Dao dao = new Dao();

    // Méthode pour valider le numéro de carte
    public boolean validate(String cardNumber) {
        // Affiche le numéro de carte reçu pour debugging
        System.out.println("Numéro de carte reçu : " + cardNumber);  // Log pour voir le numéro de carte

        if (cardNumber == null || cardNumber.length() != 16) {
            return false;  // Carte invalide si le numéro est nul ou de longueur incorrecte
        }

        // Appel à la méthode cardExists pour vérifier si la carte existe dans la base de données
        return dao.cardExists(cardNumber);
    }
}
