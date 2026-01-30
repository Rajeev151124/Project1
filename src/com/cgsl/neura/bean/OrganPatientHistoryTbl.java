package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganPatientHistoryTbl extends ActionForm implements java.io.Serializable{
	private int organPatHisId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;
	private String relationship;
	private String disease;
	private String cancerSite;
	private int ageAtOnsetOfDisease;
	private int duration;
	private String durationUom;
	private String status;
	private String caseNoIfRegAtTmh;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	public int getOrganPatHisId() {
		return organPatHisId;
	}
	public void setOrganPatHisId(int organPatHisId) {
		this.organPatHisId = organPatHisId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public String getRelationship() {
		return relationship;
	}
	public void setRelationship(String relationship) {
		this.relationship = relationship;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public String getCancerSite() {
		return cancerSite;
	}
	public void setCancerSite(String cancerSite) {
		this.cancerSite = cancerSite;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCaseNoIfRegAtTmh() {
		return caseNoIfRegAtTmh;
	}
	public void setCaseNoIfRegAtTmh(String caseNoIfRegAtTmh) {
		this.caseNoIfRegAtTmh = caseNoIfRegAtTmh;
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
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	
}
