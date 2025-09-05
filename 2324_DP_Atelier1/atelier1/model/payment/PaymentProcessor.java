package atelier1.model.payment;

/**
 * Context du pattern Strategy.
 * Classe qui utilise les différentes stratégies de paiement de manière interchangeable.
 */
public class PaymentProcessor {
    
    private IPaymentStrategy paymentStrategy;
    
    /**
     * Constructeur par défaut.
     */
    public PaymentProcessor() {
        this.paymentStrategy = null;
    }
    
    /**
     * Constructeur avec stratégie initiale.
     * 
     * @param paymentStrategy La stratégie de paiement à utiliser
     */
    public PaymentProcessor(IPaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    /**
     * Définit la stratégie de paiement à utiliser.
     * Permet de changer de méthode de paiement à l'exécution.
     * 
     * @param paymentStrategy La nouvelle stratégie de paiement
     */
    public void setPaymentStrategy(IPaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    
    /**
     * Obtient la stratégie de paiement actuelle.
     * 
     * @return La stratégie de paiement courante
     */
    public IPaymentStrategy getPaymentStrategy() {
        return this.paymentStrategy;
    }
    
    /**
     * Traite un paiement en utilisant la stratégie configurée.
     * 
     * @param amount Le montant à payer
     * @return Le résultat du traitement du paiement
     * @throws IllegalStateException Si aucune stratégie n'est configurée
     */
    public String processPayment(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("❌ Aucune méthode de paiement configurée");
        }
        
        System.out.println("💳 Traitement du paiement avec : " + paymentStrategy.getPaymentMethodName());
        return paymentStrategy.processPayment(amount);
    }
    
    /**
     * Vérifie si une stratégie de paiement est configurée.
     * 
     * @return true si une stratégie est disponible, false sinon
     */
    public boolean hasPaymentStrategy() {
        return paymentStrategy != null;
    }
    
    /**
     * Obtient le nom de la méthode de paiement actuelle.
     * 
     * @return Le nom de la méthode ou "Aucune" si non configurée
     */
    public String getCurrentPaymentMethodName() {
        return paymentStrategy != null ? paymentStrategy.getPaymentMethodName() : "Aucune";
    }
}