package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientCoMorbidTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organCoMorbidId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String  condition;
	private Integer ageOnsetDisease;
	private Integer duration;
	private String durationUom;
	private String detailsTreatement;	
	private String generatedBy;	
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganCoMorbidId() {
		return organCoMorbidId;
	}
	public void setOrganCoMorbidId(Integer organCoMorbidId) {
		this.organCoMorbidId = organCoMorbidId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public Integer getAgeOnsetDisease() {
		return ageOnsetDisease;
	}
	public void setAgeOnsetDisease(Integer ageOnsetDisease) {
		this.ageOnsetDisease = ageOnsetDisease;
	}
	public Integer getDuration() {
		return duration;
	}
	public void setDuration(Integer duration) {
		this.duration = duration;
	}
	public String getDurationUom() {
		return durationUom;
	}
	public void setDurationUom(String durationUom) {
		this.durationUom = durationUom;
	}
	public String getDetailsTreatement() {
		return detailsTreatement;
	}
	public void setDetailsTreatement(String detailsTreatement) {
		this.detailsTreatement = detailsTreatement;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}