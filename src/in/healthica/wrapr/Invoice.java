package in.healthica.wrapr;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Invoice {
    private String type="Pharmacy";
    private String reference;
    private String paymentMethod;
    private String date;
    private Map<String, ArrayList<Items>> items = new HashMap<>();

    public Invoice(){}
   
    public Invoice(String reference, String paymentMethod, String date) {
		// TODO Auto-generated constructor stub
    	super();
		this.reference = reference;
		this.paymentMethod = paymentMethod;
		this.date = date;
	}
	// Getters and Setters
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}

	public Map<String, ArrayList<Items>> getItems() {
		return items;
	}

	public void addItems(String title, ArrayList<Items> items) {
		this.items.put(title, items);
	}
	

}
