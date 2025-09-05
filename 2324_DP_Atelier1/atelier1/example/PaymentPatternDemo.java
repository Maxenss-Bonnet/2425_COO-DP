package atelier1.example;

import atelier1.model.*;
import atelier1.model.payment.*;

/**
 * Démonstration pratique des Design Patterns Strategy et Template Method
 * appliqués au système de paiement.
 */
public class PaymentPatternDemo {
    
    public static void main(String[] args) {
        System.out.println("=== DÉMONSTRATION DES DESIGN PATTERNS ===\n");
        
        // Création d'une commande avec des produits
        Order order = createSampleOrder();
        
        System.out.println("📋 Commande créée :");
        System.out.println(order.toString());
        System.out.println();
        
        // Fermeture de la commande (prérequis pour le paiement)
        order.setClosed();
        System.out.println("✅ Commande fermée et prête pour le paiement\n");
        
        // === DÉMONSTRATION 1: Paiement par Carte de Crédit ===
        System.out.println("🔷 DÉMONSTRATION 1: Paiement par Carte de Crédit");
        System.out.println("─".repeat(50));
        
        String creditCardResult = order.processOrderPayByCreditCard(
            "1234567890123456", "12/25", "123"
        );
        System.out.println(creditCardResult);
        System.out.println();
        
        // === DÉMONSTRATION 2: Paiement par PayPal ===
        System.out.println("🔷 DÉMONSTRATION 2: Paiement par PayPal");
        System.out.println("─".repeat(50));
        
        String paypalResult = order.processOrderPayByPayPal("demo@example.com", "demo");
        System.out.println(paypalResult);
        System.out.println();
        
        // === DÉMONSTRATION 3: Flexibilité du Pattern Strategy ===
        System.out.println("🔷 DÉMONSTRATION 3: Extensibilité - Nouveau type de paiement");
        System.out.println("─".repeat(60));
        
        // Création d'une nouvelle stratégie de paiement (Bitcoin simulé)
        IPaymentStrategy bitcoinStrategy = new BitcoinPaymentStrategy("1A2B3C4D5E6F");
        String bitcoinResult = order.processOrderWithStrategy(bitcoinStrategy);
        System.out.println(bitcoinResult);
        System.out.println();
        
        // === DÉMONSTRATION 4: Gestion des erreurs ===
        System.out.println("🔷 DÉMONSTRATION 4: Gestion des erreurs");
        System.out.println("─".repeat(50));
        
        String invalidCardResult = order.processOrderPayByCreditCard("123", "invalid", "xx");
        System.out.println(invalidCardResult);
        System.out.println();
        
        System.out.println("🎯 AVANTAGES DES PATTERNS DÉMONTRÉS :");
        System.out.println("• ✅ Strategy: Ajout facile de nouvelles méthodes de paiement");
        System.out.println("• ✅ Template Method: Structure commune, implémentations spécifiques");
        System.out.println("• ✅ Séparation des responsabilités: Order ≠ logique de paiement");
        System.out.println("• ✅ Extensibilité: Nouveaux types sans modification du code existant");
        System.out.println("• ✅ Maintenabilité: Code organisé et testable individuellement");
    }
    
    /**
     * Crée une commande d'exemple avec des produits simulés.
     */
    private static Order createSampleOrder() {
        Order order = new Order();
        
        // Simulation de produits (simplifiée)
        IProduct laptop = new DemoProduct("Laptop", 999);
        IProduct mouse = new DemoProduct("Souris", 25);
        
        order.addProduct(laptop, 1);
        order.addProduct(mouse, 2);
        
        return order;
    }
    
    /**
     * Classe produit simplifiée pour la démonstration.
     */
    private static class DemoProduct implements IProduct {
        private String name;
        private int price;
        
        public DemoProduct(String name, int price) {
            this.name = name;
            this.price = price;
        }
        
        @Override
        public int getPrice() {
            return price;
        }
        
        @Override
        public String toString() {
            return name;
        }
        
        // Méthodes equals et hashCode nécessaires pour Map
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            DemoProduct that = (DemoProduct) obj;
            return price == that.price && name.equals(that.name);
        }
        
        @Override
        public int hashCode() {
            return name.hashCode() + price;
        }
    }
    
    /**
     * Exemple d'extension: Nouvelle stratégie de paiement Bitcoin.
     * Démontre la facilité d'ajout de nouvelles méthodes.
     */
    private static class BitcoinPaymentStrategy extends AbstractPaymentStrategy {
        private String bitcoinAddress;
        
        public BitcoinPaymentStrategy(String bitcoinAddress) {
            this.bitcoinAddress = bitcoinAddress;
        }
        
        @Override
        public String getPaymentMethodName() {
            return "Bitcoin";
        }
        
        @Override
        protected boolean validatePaymentData() {
            return bitcoinAddress != null && bitcoinAddress.length() >= 10;
        }
        
        @Override
        protected boolean executePayment(double amount) {
            System.out.println("🔗 Connexion au réseau Bitcoin...");
            System.out.println("₿ Création de la transaction Bitcoin...");
            System.out.println("⛏️ Attente de confirmation du minage...");
            return true;
        }
        
        @Override
        protected String generateSuccessMessage(double amount) {
            String maskedAddress = bitcoinAddress.substring(0, 4) + "****" + 
                                 bitcoinAddress.substring(bitcoinAddress.length() - 4);
            return String.format("✅ Paiement %s réussi pour %.2f€ (Adresse: %s)", 
                               getPaymentMethodName(), amount, maskedAddress);
        }
    }
}