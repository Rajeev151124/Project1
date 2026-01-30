package in.healthica.wrapr;

public class Author {
    private String name;
    private String authority;
    private String reference;
    public Author() {}
    public Author(String name, String authority, String reference) {
        this.name = name;
        this.authority = authority;
        this.reference = reference;
    }
    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthority() {
        return authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }
}
