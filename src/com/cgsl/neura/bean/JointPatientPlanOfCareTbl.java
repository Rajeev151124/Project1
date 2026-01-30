package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class JointPatientPlanOfCareTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer jointPlanOfCareId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private PatientJointClinicTbl patientJointClinicTbl;
	private String planOfCare;
	private String remarks;
	private Integer newTreatmentPlan;
	private Integer modificationOfExisting;
	private String modificationofExistingReason;
	private Integer continueExistingTreatment;
	private Integer treatmentTobeStopped;
	private String treatmentTobeStoppedReason;
	private Integer noTreatment;
	private String noTreatmentReason;
	private Integer treatmentCompleted;
	private String treatmentCompletedReason;
	private Integer radicalCurative;
	private String  radicalCurativeReason;
	private Integer palliativeSymptomatic;
	private String  palliativeSymptomaticReason;
	private String newTreatmentPlanReason;
	private String continueExistingTreatmentReason;
	private Date generatedTime;	
	private String updatedBy;
	private Date updatedTime;
	
	public Integer getJointPlanOfCareId() {
		return jointPlanOfCareId;
	}
	public void setJointPlanOfCareId(Integer jointPlanOfCareId) {
		this.jointPlanOfCareId = jointPlanOfCareId;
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
	public String getPlanOfCare() {
		return planOfCare;
	}
	public void setPlanOfCare(String planOfCare) {
		this.planOfCare = planOfCare;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Integer getNewTreatmentPlan() {
		return newTreatmentPlan;
	}
	public void setNewTreatmentPlan(Integer newTreatmentPlan) {
		this.newTreatmentPlan = newTreatmentPlan;
	}
	public Integer getModificationOfExisting() {
		return modificationOfExisting;
	}
	public void setModificationOfExisting(Integer modificationOfExisting) {
		this.modificationOfExisting = modificationOfExisting;
	}
	public String getModificationofExistingReason() {
		return modificationofExistingReason;
	}
	public void setModificationofExistingReason(String modificationofExistingReason) {
		this.modificationofExistingReason = modificationofExistingReason;
	}
	public Integer getContinueExistingTreatment() {
		return continueExistingTreatment;
	}
	public void setContinueExistingTreatment(Integer continueExistingTreatment) {
		this.continueExistingTreatment = continueExistingTreatment;
	}
	public Integer getTreatmentTobeStopped() {
		return treatmentTobeStopped;
	}
	public void setTreatmentTobeStopped(Integer treatmentTobeStopped) {
		this.treatmentTobeStopped = treatmentTobeStopped;
	}
	public String getTreatmentTobeStoppedReason() {
		return treatmentTobeStoppedReason;
	}
	public void setTreatmentTobeStoppedReason(String treatmentTobeStoppedReason) {
		this.treatmentTobeStoppedReason = treatmentTobeStoppedReason;
	}
	public Integer getNoTreatment() {
		return noTreatment;
	}
	public void setNoTreatment(Integer noTreatment) {
		this.noTreatment = noTreatment;
	}
	public String getNoTreatmentReason() {
		return noTreatmentReason;
	}
	public void setNoTreatmentReason(String noTreatmentReason) {
		this.noTreatmentReason = noTreatmentReason;
	}
	public Integer getTreatmentCompleted() {
		return treatmentCompleted;
	}
	public void setTreatmentCompleted(Integer treatmentCompleted) {
		this.treatmentCompleted = treatmentCompleted;
	}
	public String getTreatmentCompletedReason() {
		return treatmentCompletedReason;
	}
	public void setTreatmentCompletedReason(String treatmentCompletedReason) {
		this.treatmentCompletedReason = treatmentCompletedReason;
	}
	public Integer getRadicalCurative() {
		return radicalCurative;
	}
	public void setRadicalCurative(Integer radicalCurative) {
		this.radicalCurative = radicalCurative;
	}
	public String getRadicalCurativeReason() {
		return radicalCurativeReason;
	}
	public void setRadicalCurativeReason(String radicalCurativeReason) {
		this.radicalCurativeReason = radicalCurativeReason;
	}
	public Integer getPalliativeSymptomatic() {
		return palliativeSymptomatic;
	}
	public void setPalliativeSymptomatic(Integer palliativeSymptomatic) {
		this.palliativeSymptomatic = palliativeSymptomatic;
	}
	public String getPalliativeSymptomaticReason() {
		return palliativeSymptomaticReason;
	}
	public void setPalliativeSymptomaticReason(String palliativeSymptomaticReason) {
		this.palliativeSymptomaticReason = palliativeSymptomaticReason;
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
	public String getContinueExistingTreatmentReason() {
		return continueExistingTreatmentReason;
	}
	public void setContinueExistingTreatmentReason(
			String continueExistingTreatmentReason) {
		this.continueExistingTreatmentReason = continueExistingTreatmentReason;
	}
	public String getNewTreatmentPlanReason() {
		return newTreatmentPlanReason;
	}
	public void setNewTreatmentPlanReason(String newTreatmentPlanReason) {
		this.newTreatmentPlanReason = newTreatmentPlanReason;
	}
	
}