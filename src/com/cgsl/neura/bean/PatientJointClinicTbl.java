package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PatientJointClinicTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer patientJointId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private Integer investigationTreatmentReview;	
	private Integer cancerStaging;
	private Integer priorTreatment;
	private Integer planOfCare;
	private Integer treatmentSummary;	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getPatientJointId() {
		return patientJointId;
	}
	public void setPatientJointId(Integer patientJointId) {
		this.patientJointId = patientJointId;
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
	public Integer getInvestigationTreatmentReview() {
		return investigationTreatmentReview;
	}
	public void setInvestigationTreatmentReview(Integer investigationTreatmentReview) {
		this.investigationTreatmentReview = investigationTreatmentReview;
	}
	public Integer getCancerStaging() {
		return cancerStaging;
	}
	public void setCancerStaging(Integer cancerStaging) {
		this.cancerStaging = cancerStaging;
	}
	public Integer getPriorTreatment() {
		return priorTreatment;
	}
	public void setPriorTreatment(Integer priorTreatment) {
		this.priorTreatment = priorTreatment;
	}
	public Integer getPlanOfCare() {
		return planOfCare;
	}
	public void setPlanOfCare(Integer planOfCare) {
		this.planOfCare = planOfCare;
	}
	public Integer getTreatmentSummary() {
		return treatmentSummary;
	}
	public void setTreatmentSummary(Integer treatmentSummary) {
		this.treatmentSummary = treatmentSummary;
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