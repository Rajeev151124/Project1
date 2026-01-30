package in.healthica.wrapr;

public class PhysicalObservations {
	
    private String name;
    private String value;
    private String unit;
    private String type ="vital";
    
    public PhysicalObservations() {}
    
    public PhysicalObservations(String name, String value,String unit) {
        this.name = name;
        this.value = value;
        this.unit = unit;
    }
    // Getters and Setters

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

}
