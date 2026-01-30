package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganPatientPastHistoryTbl extends ActionForm implements java.io.Serializable{
	private int organPatientPastHistoryId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;
	private String hisSurgeryPast;
	private String hisMajorIllPast;
	private String hisSimilarComplaintsPast;
	private String hisOthersComplaintsPast;	
	private Date generatedTime;
	private String generatedBy;
	private Date updatedTime;
	private String updatedBy;
	public int getOrganPatientPastHistoryId() {
		return organPatientPastHistoryId;
	}
	public void setOrganPatientPastHistoryId(int organPatientPastHistoryId) {
		this.organPatientPastHistoryId = organPatientPastHistoryId;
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
	public String getHisSurgeryPast() {
		return hisSurgeryPast;
	}
	public void setHisSurgeryPast(String hisSurgeryPast) {
		this.hisSurgeryPast = hisSurgeryPast;
	}
	public String getHisMajorIllPast() {
		return hisMajorIllPast;
	}
	public void setHisMajorIllPast(String hisMajorIllPast) {
		this.hisMajorIllPast = hisMajorIllPast;
	}
	public String getHisSimilarComplaintsPast() {
		return hisSimilarComplaintsPast;
	}
	public void setHisSimilarComplaintsPast(String hisSimilarComplaintsPast) {
		this.hisSimilarComplaintsPast = hisSimilarComplaintsPast;
	}
	public String getHisOthersComplaintsPast() {
		return hisOthersComplaintsPast;
	}
	public void setHisOthersComplaintsPast(String hisOthersComplaintsPast) {
		this.hisOthersComplaintsPast = hisOthersComplaintsPast;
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
	public Date getUpdatedTime() {
		return updatedTime;
	}
	public void setUpdatedTime(Date updatedTime) {
		this.updatedTime = updatedTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	
}
