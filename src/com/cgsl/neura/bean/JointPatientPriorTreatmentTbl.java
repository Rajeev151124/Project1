package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class JointPatientPriorTreatmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer jointPriorTreatmentId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private PatientJointClinicTbl patientJointClinicTbl;
	private String treatmentModality;	
	private Date treatmentDate;
	private String treatmentDetails;
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getJointPriorTreatmentId() {
		return jointPriorTreatmentId;
	}
	public void setJointPriorTreatmentId(Integer jointPriorTreatmentId) {
		this.jointPriorTreatmentId = jointPriorTreatmentId;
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
	public String getTreatmentModality() {
		return treatmentModality;
	}
	public void setTreatmentModality(String treatmentModality) {
		this.treatmentModality = treatmentModality;
	}
	public String getTreatmentDetails() {
		return treatmentDetails;
	}
	public void setTreatmentDetails(String treatmentDetails) {
		this.treatmentDetails = treatmentDetails;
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
	public Date getTreatmentDate() {
		return treatmentDate;
	}
	public void setTreatmentDate(Date treatmentDate) {
		this.treatmentDate = treatmentDate;
	}
	public PatientJointClinicTbl getPatientJointClinicTbl() {
		return patientJointClinicTbl;
	}
	public void setPatientJointClinicTbl(PatientJointClinicTbl patientJointClinicTbl) {
		this.patientJointClinicTbl = patientJointClinicTbl;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}