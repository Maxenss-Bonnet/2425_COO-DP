package atelier1.model.payment;

import java.util.HashMap;
import java.util.Map;

/**
 * Stratégie concrète pour le paiement par PayPal.
 * Implémente les méthodes abstraites du Template Method.
 */
public class PayByPayPalStrategy extends AbstractPaymentStrategy {
    
    private final String email;
    private final String password;
    
    // Simulation d'une base de données PayPal
    private static final Map<String, String> PAYPAL_DATABASE = new HashMap<>();
    static {
        PAYPAL_DATABASE.put("abcde", "abcde@cpe.fr");
        PAYPAL_DATABASE.put("fgh", "fgh@cpe.fr");
        PAYPAL_DATABASE.put("demo", "demo@example.com");
    }
    
    /**
     * Constructeur pour initialiser les données de connexion PayPal.
     * 
     * @param email L'adresse email PayPal
     * @param password Le mot de passe PayPal
     */
    public PayByPayPalStrategy(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }
    
    /**
     * Implémentation spécifique - Validation des données de connexion PayPal.
     * 
     * @return true si les données de connexion sont valides
     */
    @Override
    protected boolean validatePaymentData() {
        // Validation de l'email
        if (email == null || !email.contains("@")) {
            return false;
        }
        
        // Validation du mot de passe
        if (password == null || password.length() < 3) {
            return false;
        }
        
        // Vérification dans la "base de données" PayPal
        return email.equals(PAYPAL_DATABASE.get(password));
    }
    
    /**
     * Implémentation spécifique - Traitement du paiement par PayPal.
     * 
     * @param amount Le montant à débiter du compte PayPal
     * @return true si le débit a réussi
     */
    @Override
    protected boolean executePayment(double amount) {
        // Simulation du processus PayPal
        System.out.println("🔄 Connexion à l'API PayPal...");
        System.out.println("👤 Authentification utilisateur : " + email);
        System.out.println("💰 Débit PayPal de " + amount + "€ en cours...");
        
        // Dans un vrai système, ici se ferait l'appel API vers PayPal
        // Vérification du solde du compte, autorisation, etc.
        
        // Pour la démo, on simule un succès
        return true;
    }
    
    /**
     * Redéfinition du message de succès pour inclure l'email masqué.
     * 
     * @param amount Le montant traité avec succès
     * @return Le message de succès personnalisé
     */
    @Override
    protected String generateSuccessMessage(double amount) {
        String maskedEmail = maskEmail(email);
        return String.format("✅ Paiement %s réussi pour %.2f€ (Compte: %s)", 
                           getPaymentMethodName(), amount, maskedEmail);
    }
    
    /**
     * Méthode utilitaire pour masquer partiellement l'email.
     * 
     * @param email L'email à masquer
     * @return L'email avec le domaine masqué
     */
    private String maskEmail(String email) {
        int atIndex = email.indexOf("@");
        if (atIndex > 0) {
            String user = email.substring(0, atIndex);
            return user + "@*****.***";
        }
        return "***@*****.***";
    }
}