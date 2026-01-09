package services;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import dao.Dao;

@WebService(serviceName = "CardValidatorService", targetNamespace = "http://services/")
// ⚠️ SUPPRIMEZ CETTE LIGNE : @HandlerChain(file = "handler-chain.xml")
public class CardValidator {
    
    private Dao cardDao = new Dao();
    
    @WebMethod(operationName = "validateCard")
    public boolean validateCard(@WebParam(name = "arg0") String cardNumber) {
        System.out.println("Vérification de la carte : " + cardNumber);
        return cardDao.cardExists(cardNumber);
    }
    
    @WebMethod(operationName = "insertCard")
    public boolean insertCard(@WebParam(name = "arg0") String cardNumber) {
        System.out.println("Demande d'insertion pour : " + cardNumber);
        boolean success = cardDao.insertCard(cardNumber);
        System.out.println("Résultat de l'insertion en base : " + success);
        return success; 
    }
}