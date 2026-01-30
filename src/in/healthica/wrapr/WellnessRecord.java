package in.healthica.wrapr;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WellnessRecord {
    private String title;
    private List<Author> author = new ArrayList<>();
    private Record record;
    private List<Patient> patient = new ArrayList<>();
    private Facility facility;
    private Map<String,  ArrayList<HashMap<String, Object>>> wellness = new HashMap<>();
    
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

    public JsonObject export() {
        Gson gson = new Gson();
        JsonElement jsonElement = gson.toJsonTree(this);
        return jsonElement.getAsJsonObject();
    }

	public Map<String,  ArrayList<HashMap<String, Object>>> getWellness() {
		return wellness;
	}

	public void addWellness(String title,  ArrayList<HashMap<String, Object>> wellness) {
		this.wellness.put(title, wellness);
	}

	
}
