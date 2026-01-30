package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class JointPatientInvestigationTreatmentReviewTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer jointPatientInvestigationId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private PatientJointClinicTbl patientJointClinicTbl;
	private String investigation;	
	private Date reportDate;
	private String impressionSignificantFindings;
	
	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	
	
	public Integer getJointPatientInvestigationId() {
		return jointPatientInvestigationId;
	}
	public void setJointPatientInvestigationId(Integer jointPatientInvestigationId) {
		this.jointPatientInvestigationId = jointPatientInvestigationId;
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
	public String getInvestigation() {
		return investigation;
	}
	public void setInvestigation(String investigation) {
		this.investigation = investigation;
	}
	public Date getReportDate() {
		return reportDate;
	}
	public void setReportDate(Date reportDate) {
		this.reportDate = reportDate;
	}
	public String getImpressionSignificantFindings() {
		return impressionSignificantFindings;
	}
	public void setImpressionSignificantFindings(
			String impressionSignificantFindings) {
		this.impressionSignificantFindings = impressionSignificantFindings;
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
	public PatientJointClinicTbl getPatientJointClinicTbl() {
		return patientJointClinicTbl;
	}
	public void setPatientJointClinicTbl(PatientJointClinicTbl patientJointClinicTbl) {
		this.patientJointClinicTbl = patientJointClinicTbl;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}