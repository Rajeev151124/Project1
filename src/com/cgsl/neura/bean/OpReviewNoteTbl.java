package com.cgsl.neura.bean;

import java.util.Date;

public class OpReviewNoteTbl {
	
	private Integer opReviewId;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;	
	private String complaintsClinicalFindings;
	private String advise;
	private MasterDepartmentTbl masterDepartmentTbl;	
	private EmpDetailsTbl  empDetailsTbl;	
	private String remarks;
	private String investigations;
	private String medications;
	private String planOfCare;
	private String admit;
	private String referralDept;
	private String referralDoctor;
	private Date reviewdate;
	
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	
	private String signOff;
	
	
	public Integer getOpReviewId() {
		return opReviewId;
	}
	public void setOpReviewId(Integer opReviewId) {
		this.opReviewId = opReviewId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public String getComplaintsClinicalFindings() {
		return complaintsClinicalFindings;
	}
	public void setComplaintsClinicalFindings(String complaintsClinicalFindings) {
		this.complaintsClinicalFindings = complaintsClinicalFindings;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getInvestigations() {
		return investigations;
	}
	public void setInvestigations(String investigations) {
		this.investigations = investigations;
	}
	public String getMedications() {
		return medications;
	}
	public void setMedications(String medications) {
		this.medications = medications;
	}
	public String getPlanOfCare() {
		return planOfCare;
	}
	public void setPlanOfCare(String planOfCare) {
		this.planOfCare = planOfCare;
	}
	public String getAdmit() {
		return admit;
	}
	public void setAdmit(String admit) {
		this.admit = admit;
	}
	public String getReferralDept() {
		return referralDept;
	}
	public void setReferralDept(String referralDept) {
		this.referralDept = referralDept;
	}
	public String getReferralDoctor() {
		return referralDoctor;
	}
	public void setReferralDoctor(String referralDoctor) {
		this.referralDoctor = referralDoctor;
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
	public Date getReviewdate() {
		return reviewdate;
	}
	public void setReviewdate(Date reviewdate) {
		this.reviewdate = reviewdate;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public String getSignOff() {
		return signOff;
	}
	public void setSignOff(String signOff) {
		this.signOff = signOff;
	}
	public String getAdvise() {
		return advise;
	}
	public void setAdvise(String advise) {
		this.advise = advise;
	}
	
	
	
	
	
}
