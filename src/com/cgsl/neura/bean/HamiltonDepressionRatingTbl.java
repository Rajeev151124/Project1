package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

import org.apache.struts.action.ActionForm;

public class HamiltonDepressionRatingTbl extends ActionForm implements Serializable {
	
	private Integer hamiltonDepressionId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private String depressedMood;
	private String feelingsOfGuilt;	
	private String suicide;                                                                                                   
	private String insomniaEarly;
	private String insomniaMiddle;
	private String insomniaLate;
	private String workAndActivities;
	private String retardation;
	private String agitation;
	private String anxietyPsychic;
	private String anxietySomatic;
	private String somaticSymptomsGastrointestinal;
	private String somaticSymptomsGeneral;
	private String genitalSymptoms;
	private String hypochondriasis;
	private String ratingByHistory;
	private String ratingByWard;
	private String insight;
	private String symptomsMorningEvening;
	private String rateSeverity;
	private String depersonalizationAndDerealization;
	private String paranoidSymptoms;
	private String obsessionalSymptoms;
	private String total;
	private String signOff;
	private String generatedBy;
	private Date generatedDateTime;
	public Integer getHamiltonDepressionId() {
		return hamiltonDepressionId;
	}
	public void setHamiltonDepressionId(Integer hamiltonDepressionId) {
		this.hamiltonDepressionId = hamiltonDepressionId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public String getDepressedMood() {
		return depressedMood;
	}
	public void setDepressedMood(String depressedMood) {
		this.depressedMood = depressedMood;
	}
	public String getFeelingsOfGuilt() {
		return feelingsOfGuilt;
	}
	public void setFeelingsOfGuilt(String feelingsOfGuilt) {
		this.feelingsOfGuilt = feelingsOfGuilt;
	}
	public String getSuicide() {
		return suicide;
	}
	public void setSuicide(String suicide) {
		this.suicide = suicide;
	}
	public String getInsomniaEarly() {
		return insomniaEarly;
	}
	public void setInsomniaEarly(String insomniaEarly) {
		this.insomniaEarly = insomniaEarly;
	}
	public String getInsomniaMiddle() {
		return insomniaMiddle;
	}
	public void setInsomniaMiddle(String insomniaMiddle) {
		this.insomniaMiddle = insomniaMiddle;
	}
	public String getInsomniaLate() {
		return insomniaLate;
	}
	public void setInsomniaLate(String insomniaLate) {
		this.insomniaLate = insomniaLate;
	}
	public String getWorkAndActivities() {
		return workAndActivities;
	}
	public void setWorkAndActivities(String workAndActivities) {
		this.workAndActivities = workAndActivities;
	}
	public String getRetardation() {
		return retardation;
	}
	public void setRetardation(String retardation) {
		this.retardation = retardation;
	}
	public String getAgitation() {
		return agitation;
	}
	public void setAgitation(String agitation) {
		this.agitation = agitation;
	}
	public String getAnxietyPsychic() {
		return anxietyPsychic;
	}
	public void setAnxietyPsychic(String anxietyPsychic) {
		this.anxietyPsychic = anxietyPsychic;
	}
	public String getAnxietySomatic() {
		return anxietySomatic;
	}
	public void setAnxietySomatic(String anxietySomatic) {
		this.anxietySomatic = anxietySomatic;
	}
	public String getSomaticSymptomsGastrointestinal() {
		return somaticSymptomsGastrointestinal;
	}
	public void setSomaticSymptomsGastrointestinal(
			String somaticSymptomsGastrointestinal) {
		this.somaticSymptomsGastrointestinal = somaticSymptomsGastrointestinal;
	}
	public String getSomaticSymptomsGeneral() {
		return somaticSymptomsGeneral;
	}
	public void setSomaticSymptomsGeneral(String somaticSymptomsGeneral) {
		this.somaticSymptomsGeneral = somaticSymptomsGeneral;
	}
	public String getGenitalSymptoms() {
		return genitalSymptoms;
	}
	public void setGenitalSymptoms(String genitalSymptoms) {
		this.genitalSymptoms = genitalSymptoms;
	}
	public String getHypochondriasis() {
		return hypochondriasis;
	}
	public void setHypochondriasis(String hypochondriasis) {
		this.hypochondriasis = hypochondriasis;
	}
	public String getRatingByHistory() {
		return ratingByHistory;
	}
	public void setRatingByHistory(String ratingByHistory) {
		this.ratingByHistory = ratingByHistory;
	}
	public String getRatingByWard() {
		return ratingByWard;
	}
	public void setRatingByWard(String ratingByWard) {
		this.ratingByWard = ratingByWard;
	}
	public String getInsight() {
		return insight;
	}
	public void setInsight(String insight) {
		this.insight = insight;
	}
	public String getSymptomsMorningEvening() {
		return symptomsMorningEvening;
	}
	public void setSymptomsMorningEvening(String symptomsMorningEvening) {
		this.symptomsMorningEvening = symptomsMorningEvening;
	}
	public String getRateSeverity() {
		return rateSeverity;
	}
	public void setRateSeverity(String rateSeverity) {
		this.rateSeverity = rateSeverity;
	}
	public String getDepersonalizationAndDerealization() {
		return depersonalizationAndDerealization;
	}
	public void setDepersonalizationAndDerealization(
			String depersonalizationAndDerealization) {
		this.depersonalizationAndDerealization = depersonalizationAndDerealization;
	}
	public String getParanoidSymptoms() {
		return paranoidSymptoms;
	}
	public void setParanoidSymptoms(String paranoidSymptoms) {
		this.paranoidSymptoms = paranoidSymptoms;
	}
	public String getObsessionalSymptoms() {
		return obsessionalSymptoms;
	}
	public void setObsessionalSymptoms(String obsessionalSymptoms) {
		this.obsessionalSymptoms = obsessionalSymptoms;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDateTime() {
		return generatedDateTime;
	}
	public void setGeneratedDateTime(Date generatedDateTime) {
		this.generatedDateTime = generatedDateTime;
	}
	
}
