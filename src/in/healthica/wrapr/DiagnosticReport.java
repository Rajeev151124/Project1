package in.healthica.wrapr;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

import java.util.ArrayList;
import java.util.List;

public class DiagnosticReport {
    private String title;
    private List<Author> author = new ArrayList<>();;
    private Record record;
    private String remark;
    private String comment;
    private List<Patient> patient = new ArrayList<>();;
    private Facility facility;
    private String testType;
    private String custom;
    private List<Observation> observations = new ArrayList<>();;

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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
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

    public String getTestType() {
        return testType;
    }

    public void setTestType(String testType) {
        this.testType = testType;
    }

    public List<Observation> getObservations() {
        return observations;
    }

    public void setObservations(List<Observation> observations) {
        this.observations = observations;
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

    public void addObservation(Observation observation) {
        if (this.observations != null) {
            this.observations.add(observation);
        }
    }

    public JsonObject export() {
        Gson gson = new Gson();
        JsonElement jsonElement = gson.toJsonTree(this);
        return jsonElement.getAsJsonObject();
    }

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getCustom() {
		return custom;
	}

	public void setCustom(String custom) {
		this.custom = custom;
	}
    
}
