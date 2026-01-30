package in.healthica.wrapr;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

import java.util.ArrayList;
import java.util.List;

public class HealthRecord {
    private String title;
    private List<Author> author = new ArrayList<>();;
    private Record record;
    private String remark;
    private List<Patient> patient = new ArrayList<>();;
    private Facility facility;
    private List<Attachment> attachments = new ArrayList<>();;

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

    
    public List<Attachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<Attachment> attachments) {
        this.attachments = attachments;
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
    public void addAttachment(Attachment attachments) {
        if (this.attachments != null) {
            this.attachments.add(attachments);
        }
    }

    public JsonObject export() {
        Gson gson = new Gson();
        JsonElement jsonElement = gson.toJsonTree(this);
        return jsonElement.getAsJsonObject();
    }
}
