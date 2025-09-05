package atelier1.model;

import java.util.HashMap;
import java.util.Map;
import atelier1.model.payment.*;

public class Order implements IOrder {

	private Map<IProduct, Integer> products;
	private int totalCost;
	private boolean isClosed;
	private PaymentProcessor paymentProcessor;

	public Order(){
		this.products = new HashMap<IProduct, Integer>();
		this.totalCost = 0;
		this.isClosed = false;
		this.paymentProcessor = new PaymentProcessor();
	}

	@Override
	public void addProduct(IProduct product, int qty) {

		int count = 0;
		if (this.products.containsKey(product)) {
			count = this.products.get(product);
		}
		count += qty;
		this.products.put(product,count);
		this.totalCost += product.getPrice() * qty;
	}

	@Override
	public void removeProduct(IProduct product, int qty) {
		int count = this.products.get(product);
		if (count != 0) { 
			if (qty < count) {
				this.products.put(product,count-qty);
				this.totalCost -= product.getPrice() * qty;
			}
			else{
				this.totalCost -= product.getPrice() * count;
				this.products.remove(product);
			}
		}
	}

	@Override
	public void setClosed() {
		isClosed = true;
	}

	@Override
	public String toString() {
		return "Order [ShoppingCart = " + products + "\n TotalCost = " + totalCost + "]";
	}

	@Override
	public String processOrderPayByCreditCard(String number, String date, String cvv) {
		if (!this.isClosed) {
			return "❌ Erreur : La commande doit être fermée avant le paiement";
		}
		
		if (this.totalCost == 0.0) {
			return "❌ Erreur : Aucun montant à payer";
		}
		
		// Configuration de la stratégie de paiement par carte
		PayByCreditCardStrategy creditCardStrategy = new PayByCreditCardStrategy(number, date, cvv);
		paymentProcessor.setPaymentStrategy(creditCardStrategy);
		
		// Traitement du paiement avec les patterns Strategy + Template Method
		String result = paymentProcessor.processPayment(this.totalCost);
		
		// Ajout des détails de la commande au résultat
		if (result.contains("✅")) {
			result += "\n" + this.toString();
		}
		
		return result;
	}

	@Override
	public String processOrderPayByPayPal(String email, String password) {
		if (!this.isClosed) {
			return "❌ Erreur : La commande doit être fermée avant le paiement";
		}
		
		if (this.totalCost == 0.0) {
			return "❌ Erreur : Aucun montant à payer";
		}
		
		// Configuration de la stratégie de paiement PayPal
		PayByPayPalStrategy paypalStrategy = new PayByPayPalStrategy(email, password);
		paymentProcessor.setPaymentStrategy(paypalStrategy);
		
		// Traitement du paiement avec les patterns Strategy + Template Method
		String result = paymentProcessor.processPayment(this.totalCost);
		
		// Ajout des détails de la commande au résultat
		if (result.contains("✅")) {
			result += "\n" + this.toString();
		}
		
		return result;
	}
	
	/**
	 * Nouvelle méthode générique pour traiter n'importe quel type de paiement.
	 * Démontre la flexibilité du pattern Strategy.
	 * 
	 * @param paymentStrategy La stratégie de paiement à utiliser
	 * @return Le résultat du traitement
	 */
	public String processOrderWithStrategy(IPaymentStrategy paymentStrategy) {
		if (!this.isClosed) {
			return "❌ Erreur : La commande doit être fermée avant le paiement";
		}
		
		if (this.totalCost == 0.0) {
			return "❌ Erreur : Aucun montant à payer";
		}
		
		paymentProcessor.setPaymentStrategy(paymentStrategy);
		String result = paymentProcessor.processPayment(this.totalCost);
		
		if (result.contains("✅")) {
			result += "\n" + this.toString();
		}
		
		return result;
	}

}
