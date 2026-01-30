package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientInitialAssesmentTbl;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientSystemicExaminationTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer systemicId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String cardioVascularSystem;
	private String respiratorySystem;
	private String centralNervousSystem;
	private String abdominalExamination;
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	
	public Integer getSystemicId() {
		return systemicId;
	}
	public void setSystemicId(Integer systemicId) {
		this.systemicId = systemicId;
	}
	public String getCardioVascularSystem() {
		return cardioVascularSystem;
	}
	public void setCardioVascularSystem(String cardioVascularSystem) {
		this.cardioVascularSystem = cardioVascularSystem;
	}
	public String getRespiratorySystem() {
		return respiratorySystem;
	}
	public void setRespiratorySystem(String respiratorySystem) {
		this.respiratorySystem = respiratorySystem;
	}
	public String getCentralNervousSystem() {
		return centralNervousSystem;
	}
	public void setCentralNervousSystem(String centralNervousSystem) {
		this.centralNervousSystem = centralNervousSystem;
	}
	public String getAbdominalExamination() {
		return abdominalExamination;
	}
	public void setAbdominalExamination(String abdominalExamination) {
		this.abdominalExamination = abdominalExamination;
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