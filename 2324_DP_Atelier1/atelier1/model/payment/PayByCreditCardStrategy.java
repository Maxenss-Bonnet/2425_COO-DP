package atelier1.model.payment;

/**
 * Stratégie concrète pour le paiement par carte de crédit.
 * Implémente les méthodes abstraites du Template Method.
 */
public class PayByCreditCardStrategy extends AbstractPaymentStrategy {
    
    private final String cardNumber;
    private final String expirationDate;
    private final String cvv;
    
    /**
     * Constructeur pour initialiser les données de la carte de crédit.
     * 
     * @param cardNumber Le numéro de carte
     * @param expirationDate La date d'expiration
     * @param cvv Le code CVV
     */
    public PayByCreditCardStrategy(String cardNumber, String expirationDate, String cvv) {
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.cvv = cvv;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "Carte de Crédit";
    }
    
    /**
     * Implémentation spécifique - Validation des données de carte de crédit.
     * 
     * @return true si les données de carte sont valides
     */
    @Override
    protected boolean validatePaymentData() {
        // Validation du numéro de carte (simplifié)
        if (cardNumber == null || cardNumber.length() < 16) {
            return false;
        }
        
        // Validation de la date d'expiration (simplifié)
        if (expirationDate == null || expirationDate.length() != 5) {
            return false;
        }
        
        // Validation du CVV (simplifié)
        if (cvv == null || cvv.length() != 3) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Implémentation spécifique - Traitement du paiement par carte de crédit.
     * 
     * @param amount Le montant à débiter
     * @return true si le débit a réussi
     */
    @Override
    protected boolean executePayment(double amount) {
        // Simulation du processus de débit de carte
        System.out.println("🔄 Connexion au service bancaire...");
        System.out.println("💳 Validation des informations de carte...");
        System.out.println("💰 Débit de " + amount + "€ en cours...");
        
        // Dans un vrai système, ici se ferait l'appel API vers la banque
        // Pour la démo, on simule un succès
        return true;
    }
    
    /**
     * Redéfinition du message de succès pour inclure les 4 derniers chiffres.
     * 
     * @param amount Le montant traité avec succès
     * @return Le message de succès personnalisé
     */
    @Override
    protected String generateSuccessMessage(double amount) {
        String maskedCard = "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
        return String.format("✅ Paiement par %s réussi pour %.2f€ (Carte: %s)", 
                           getPaymentMethodName(), amount, maskedCard);
    }
}