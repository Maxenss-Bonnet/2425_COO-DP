package atelier1.model.payment;

/**
 * Classe abstraite implémentant le pattern Template Method.
 * Définit le squelette de l'algorithme de paiement avec des étapes personnalisables.
 */
public abstract class AbstractPaymentStrategy implements IPaymentStrategy {

    /**
     * Template Method qui définit l'algorithme de paiement.
     * Cette méthode est finale pour éviter la redéfinition de l'algorithme.
     * 
     * @param amount Le montant à payer
     * @return Le message de résultat du traitement
     */
    @Override
    public final String processPayment(double amount) {
        // Étape 1 : Vérifier les prérequis
        if (!isPaymentValid(amount)) {
            return generateErrorMessage("Montant de paiement invalide");
        }
        
        // Étape 2 : Valider les données de paiement (spécifique à chaque méthode)
        if (!validatePaymentData()) {
            return generateErrorMessage("Données de paiement invalides");
        }
        
        // Étape 3 : Traiter le paiement (spécifique à chaque méthode)
        boolean paymentResult = executePayment(amount);
        
        // Étape 4 : Générer le message de retour
        if (paymentResult) {
            return generateSuccessMessage(amount);
        } else {
            return generateErrorMessage("Échec du traitement du paiement");
        }
    }
    
    /**
     * Méthode concrète - Validation générale du montant.
     * 
     * @param amount Le montant à valider
     * @return true si le montant est valide, false sinon
     */
    protected boolean isPaymentValid(double amount) {
        return amount > 0;
    }
    
    /**
     * Méthode abstraite - Validation des données spécifiques à chaque méthode.
     * Chaque sous-classe doit implémenter sa propre logique de validation.
     * 
     * @return true si les données sont valides, false sinon
     */
    protected abstract boolean validatePaymentData();
    
    /**
     * Méthode abstraite - Exécution du paiement spécifique à chaque méthode.
     * Chaque sous-classe doit implémenter sa propre logique de traitement.
     * 
     * @param amount Le montant à traiter
     * @return true si le paiement a réussi, false sinon
     */
    protected abstract boolean executePayment(double amount);
    
    /**
     * Hook Method - Méthode de crochet pour personnaliser le message de succès.
     * Par défaut, retourne un message générique, mais peut être redéfinie.
     * 
     * @param amount Le montant traité avec succès
     * @return Le message de succès
     */
    protected String generateSuccessMessage(double amount) {
        return String.format("✅ Paiement %s réussi pour %.2f€", 
                           getPaymentMethodName(), amount);
    }
    
    /**
     * Hook Method - Méthode de crochet pour personnaliser le message d'erreur.
     * Par défaut, retourne un message générique, mais peut être redéfinie.
     * 
     * @param errorMessage Le message d'erreur spécifique
     * @return Le message d'erreur formaté
     */
    protected String generateErrorMessage(String errorMessage) {
        return String.format("❌ Échec paiement %s : %s", 
                           getPaymentMethodName(), errorMessage);
    }
}