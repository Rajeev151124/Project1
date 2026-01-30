package in.healthica.wrapr;

public class Record {
    private String type;
    private String bundle;
    private Double version;
    private String reference;
    private String timestamp;
    private String encounterTimestamp;
    private String visit;

    public Record(String type, String bundle, Double version, String reference, String timestamp,String visit) {
        this.type = type;
        this.bundle = bundle;
        this.version = version;
        this.reference = reference;
        this.timestamp = timestamp;
        this.visit = visit;
    }

    // Getters and Setters
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBundle() {
        return bundle;
    }

    public void setBundle(String bundle) {
        this.bundle = bundle;
    }

    public Double getVersion() {
        return version;
    }

    public void setVersion(Double version) {
        this.version = version;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getEncounterTimestamp() {
        return encounterTimestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
    
    public void setEncounter(String encounterTimestamp) {
        this.encounterTimestamp = encounterTimestamp;
    }

	public String getVisit() {
		return visit;
	}

	public void setVisit(String visit) {
		this.visit = visit;
	}
    
}
