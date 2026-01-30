package in.healthica.wrapr;

public class Facility {
    private String name;
    private String address;
    private String contact;
    private String reference;

    public Facility(){}
    public Facility(String name, String address, String contact, String reference) {
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.reference = reference;
    }
    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}
