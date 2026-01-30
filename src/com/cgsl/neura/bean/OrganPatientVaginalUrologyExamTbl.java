package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientVaginalUrologyExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organRectalVaginalId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String findings;
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganRectalVaginalId() {
		return organRectalVaginalId;
	}
	public void setOrganRectalVaginalId(Integer organRectalVaginalId) {
		this.organRectalVaginalId = organRectalVaginalId;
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
	public String getFindings() {
		return findings;
	}
	public void setFindings(String findings) {
		this.findings = findings;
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
	
	
	
	
	
	
