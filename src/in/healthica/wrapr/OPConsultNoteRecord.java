package in.healthica.wrapr;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

import java.util.ArrayList;
import java.util.List;

public class OPConsultNoteRecord {
    private String title;
    private List<Author> author = new ArrayList<>();
    private Record record;
    private List<Patient> patient = new ArrayList<>();
    private Facility facility;
    private List<String> medicalHistory = new ArrayList<>();
    private List<String> diagnosis = new ArrayList<>();
    private List<String> advices = new ArrayList<>();
    private List<String> complaints = new ArrayList<>();
    private List<String> allergies = new ArrayList<>();
    private List<Medicines> medicines = new ArrayList<>();
    private List<PhysicalObservations> physicalObservations = new ArrayList<>();    
    private String followup;
	private String followupMessage;
    private List<Attachment> attachments = new ArrayList<>();;

    public String getFollowup() {
		return followup;
	}

	public void setFollowup(String followup) {
		this.followup = followup;
	}

	public String getFollowupMessage() {
		return followupMessage;
	}

	public void setFollowupMessage(String followupMessage) {
		this.followupMessage = followupMessage;
	}
    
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

	public List<String> getMedicalHistory() {
		return medicalHistory;
	}

	public void setMedicalHistory(List<String> medicalHistory) {
		this.medicalHistory = medicalHistory;
	}

	public void addMedicalHistory(String medicalHistory) {
	        if (this.medicalHistory != null) {
	            this.medicalHistory.add(medicalHistory);
	        }
	    }

	public List<String> getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(List<String> diagnosis) {
		this.diagnosis = diagnosis;
	}
	public void addDiagnosis(String diagnosis) {
        if (this.diagnosis != null) {
            this.diagnosis.add(diagnosis);
        }
    }

	public List<String> getAdvices() {
		return advices;
	}

	public void setAdvices(List<String> advices) {
		this.advices = advices;
	}
	public void addAdvices(String advices) {
        if (this.advices != null) {
            this.advices.add(advices);
        }
    }

	public List<String> getComplaints() {
		return complaints;
	}

	public void setComplaints(List<String> complaints) {
		this.complaints = complaints;
	}
	public void addComplaints(String complaints) {
        if (this.complaints != null) {
            this.complaints.add(complaints);
        }
    }

	public List<String> getAllergies() {
		return allergies;
	}

	public void setAllergies(List<String> allergies) {
		this.allergies = allergies;
	}
	public void addAllergies(String allergies) {
        if (this.allergies != null) {
            this.allergies.add(allergies);
        }
    }
	
	public List<Medicines> getMedicines() {
		return medicines;
	}

	public void setMedicines(List<Medicines> medicines) {
		this.medicines = medicines;
	}
	public void addMedicines(Medicines medicines) {
        if (this.medicines != null) {
            this.medicines.add(medicines);
        }
    }

	public List<PhysicalObservations> getPhysicalObservations() {
		return physicalObservations;
	}

	public void setPhysicalObservations(List<PhysicalObservations> physicalObservations) {
		this.physicalObservations = physicalObservations;
	}
	public void addPhysicalObservations(PhysicalObservations physicalObservations) {
        if (this.physicalObservations != null) {
            this.physicalObservations.add(physicalObservations);
        }
    }
    
    public List<Attachment> getAttachments() {
        return attachments;
    }

    public void setAttachments(List<Attachment> attachments) {
        this.attachments = attachments;
    }
    
    public void addAttachment(Attachment attachments) {
        if (this.attachments != null) {
            this.attachments.add(attachments);
        }
    }
}
