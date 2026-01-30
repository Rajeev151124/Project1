package in.healthica.wrapr;

public class Patient {
    private String name;
    private String dob;
    private String gender;
    private String reference;
    private String abhaAddress;
    private String abhaNumber;
    
    public Patient(){}
    public Patient(String name, String dob, String gender, String reference,String abhaNumber,String abhaAddress) {
        this.dob = dob;
        this.name = name;
        this.gender = gender;
        this.reference = reference;
        this.abhaNumber = abhaNumber;
        this.abhaAddress = abhaAddress;
    }

    public String getAbhaAddress() {
		return abhaAddress;
	}
	public void setAbhaAddress(String abhaAddress) {
		this.abhaAddress = abhaAddress;
	}
	public String getAbhaNumber() {
		return abhaNumber;
	}
	public void setAbhaNumber(String abhaNumber) {
		this.abhaNumber = abhaNumber;
	}
	public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}
