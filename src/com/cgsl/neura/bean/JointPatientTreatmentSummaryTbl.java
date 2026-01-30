package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class JointPatientTreatmentSummaryTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer jointTreatmentSummaryId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private PatientJointClinicTbl patientJointClinicTbl;
	private String chemotherapy;
	private String chemotherapyRemarks;
	private String surgeryRemarks;
	private String radiotherapy;
	private String radiotherapyRemarks;
	private String additional;
	private String additionalRemarks;
	private String treatmentDetails;
	private Date dateOfCompletion;
	
	private Date generatedTime;	
	private String updatedBy;
	private Date updatedTime;
	
	private String tumor;
	
	public Integer getJointTreatmentSummaryId() {
		return jointTreatmentSummaryId;
	}
	public void setJointTreatmentSummaryId(Integer jointTreatmentSummaryId) {
		this.jointTreatmentSummaryId = jointTreatmentSummaryId;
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
	
	public String getChemotherapy() {
		return chemotherapy;
	}
	public void setChemotherapy(String chemotherapy) {
		this.chemotherapy = chemotherapy;
	}
	public String getChemotherapyRemarks() {
		return chemotherapyRemarks;
	}
	public void setChemotherapyRemarks(String chemotherapyRemarks) {
		this.chemotherapyRemarks = chemotherapyRemarks;
	}
	public String getSurgeryRemarks() {
		return surgeryRemarks;
	}
	public void setSurgeryRemarks(String surgeryRemarks) {
		this.surgeryRemarks = surgeryRemarks;
	}
	
	public String getRadiotherapyRemarks() {
		return radiotherapyRemarks;
	}
	public void setRadiotherapyRemarks(String radiotherapyRemarks) {
		this.radiotherapyRemarks = radiotherapyRemarks;
	}
	
	public String getAdditionalRemarks() {
		return additionalRemarks;
	}
	public void setAdditionalRemarks(String additionalRemarks) {
		this.additionalRemarks = additionalRemarks;
	}
	public String getTreatmentDetails() {
		return treatmentDetails;
	}
	public void setTreatmentDetails(String treatmentDetails) {
		this.treatmentDetails = treatmentDetails;
	}
	public Date getDateOfCompletion() {
		return dateOfCompletion;
	}
	public void setDateOfCompletion(Date dateOfCompletion) {
		this.dateOfCompletion = dateOfCompletion;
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
	public PatientJointClinicTbl getPatientJointClinicTbl() {
		return patientJointClinicTbl;
	}
	public void setPatientJointClinicTbl(PatientJointClinicTbl patientJointClinicTbl) {
		this.patientJointClinicTbl = patientJointClinicTbl;
	}
	public String getRadiotherapy() {
		return radiotherapy;
	}
	public void setRadiotherapy(String radiotherapy) {
		this.radiotherapy = radiotherapy;
	}
	public String getAdditional() {
		return additional;
	}
	public void setAdditional(String additional) {
		this.additional = additional;
	}
	public String getTumor() {
		return tumor;
	}
	public void setTumor(String tumor) {
		this.tumor = tumor;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}