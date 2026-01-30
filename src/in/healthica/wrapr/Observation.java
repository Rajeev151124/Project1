package in.healthica.wrapr;

public class Observation {
    private String name;
    private String type;
    private String value;
    public Observation() {}
    public Observation(String name, String type, String value) {
        this.name = name;
        this.type = type;
    	value = value.replaceAll("[^\\x00-\\x7F]", "");
        this.value = value;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
    	value = value.replaceAll("[^\\x00-\\x7F]", "");
        this.value = value;
    }
}
