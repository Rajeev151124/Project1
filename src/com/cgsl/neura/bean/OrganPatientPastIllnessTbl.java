package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganPatientPastIllnessTbl extends ActionForm implements java.io.Serializable{
	private int organPatIllId;
	private String condition;
	private int ageAtOnsetOfDisease;
	private int duration;
	private String durationUom;
	private String detailsConditionsTreatment;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	
	
	public int getOrganPatIllId() {
		return organPatIllId;
	}
	public void setOrganPatIllId(int organPatIllId) {
		this.organPatIllId = organPatIllId;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public int getAgeAtOnsetOfDisease() {
		return ageAtOnsetOfDisease;
	}
	public void setAgeAtOnsetOfDisease(int ageAtOnsetOfDisease) {
		this.ageAtOnsetOfDisease = ageAtOnsetOfDisease;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public String getDurationUom() {
		return durationUom;
	}
	public void setDurationUom(String durationUom) {
		this.durationUom = durationUom;
	}
	public String getDetailsConditionsTreatment() {
		return detailsConditionsTreatment;
	}
	public void setDetailsConditionsTreatment(String detailsConditionsTreatment) {
		this.detailsConditionsTreatment = detailsConditionsTreatment;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	
	
	
	
	
	
	
	
	
	
	
}
