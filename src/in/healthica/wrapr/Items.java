package in.healthica.wrapr;

public class Items {
	
    private String name;
    private String lotNumber;
    private String expiryOn;
    private String quantity;
    private String mrp;
    private String discount;
    private String gst;
    private String bmi;
    
    public Items() {}
    
    public Items(String name, String lotNumber,String expiryOn,String quantity,String mrp,String discount,String gst) {
        this.name = name;
        this.lotNumber = lotNumber;
        this.expiryOn = expiryOn;
        this.quantity = quantity;
        this.mrp = mrp;
        this.discount = discount;
        this.gst = gst;
    }
    // Getters and Setters

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(String lotNumber) {
		this.lotNumber = lotNumber;
	}

	public String getExpiryOn() {
		return expiryOn;
	}

	public void setExpiryOn(String expiryOn) {
		this.expiryOn = expiryOn;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getMrp() {
		return mrp;
	}

	public void setMrp(String mrp) {
		this.mrp = mrp;
	}

	public String getDiscount() {
		return discount;
	}

	public void setDiscount(String discount) {
		this.discount = discount;
	}

	public String getGst() {
		return gst;
	}

	public void setGst(String gst) {
		this.gst = gst;
	}

	public String getBmi() {
		return bmi;
	}

	public void setBmi(String bmi) {
		this.bmi = bmi;
	}

}
