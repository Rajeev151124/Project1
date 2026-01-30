package in.healthica.wrapr;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

import java.util.ArrayList;
import java.util.List;

public class ImmunizationRecord {
    private String title;
    private List<Author> author = new ArrayList<>();;
    private Record record;
    private List<Patient> patient = new ArrayList<>();;
    private Facility facility;
    private List<Immunization> immunizations = new ArrayList<>();;

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Author> getAuthor() {
        return author;
    }

    public void setAuthor(List<Author> author) {
        this.author = author;
    }

    public Record getRecord() {
        return record;
    }

    public void setRecord(Record record) {
        this.record = record;
    }

    public List<Patient> getPatient() {
        return patient;
    }

    public void setPatient(List<Patient> patient) {
        this.patient = patient;
    }

    public Facility getFacility() {
        return facility;
    }

    public void setFacility(Facility facility) {
        this.facility = facility;
    }

    public List<Immunization> getImmunizations() {
		return immunizations;
	}

	public void setImmunizations(List<Immunization> immunizations) {
		this.immunizations = immunizations;
	}

	public void addAuthor(Author author) {
        if (this.author != null) {
            this.author.add(author);
        }
    }

    public void addPatient(Patient patient) {
        if (this.patient != null) {
            this.patient.add(patient);
        }
    }
    public void addImmunization(Immunization imm) {
        if (this.immunizations != null) {
            this.immunizations.add(imm);
        }
    }

    public JsonObject export() {
        Gson gson = new Gson();
        JsonElement jsonElement = gson.toJsonTree(this);
        return jsonElement.getAsJsonObject();
    }
}
