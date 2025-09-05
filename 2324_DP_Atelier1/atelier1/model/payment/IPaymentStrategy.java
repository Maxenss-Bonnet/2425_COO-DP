package atelier1.model.payment;

/**
 * Interface Strategy pour les méthodes de paiement.
 * Définit le contrat commun à toutes les stratégies de paiement.
 */
public interface IPaymentStrategy {
    
    /**
     * Traite le paiement pour une commande donnée.
     * 
     * @param amount Le montant total à payer
     * @return Le message de résultat du paiement (succès ou échec)
     */
    String processPayment(double amount);
    
    /**
     * Retourne le nom de la méthode de paiement.
     * 
     * @return Le nom de la stratégie de paiement
     */
    String getPaymentMethodName();
}