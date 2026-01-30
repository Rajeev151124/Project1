package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class FitnessCertificateTbl extends ActionForm{
	
	//fitness certificate fields start
	
	private Integer fitnessId;
	private MasterLocationTbl masterLocationTbl;
	private String SicknessId;
	private String employeeId;
	private String patName;
	private String fatherName;
	private String age;
	private String purposeOf;
	private String medOfficer;
	private String regNo;
	private String status;
	private Date date;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Byte approveFlag;
	private String remarks;
	private String approvedBy;
	private Date approvedDate;
	private String approvedDesg;
	private Byte cancelFlag;
	private String cancelRemarks;
	private String designation;
	
	
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Byte getApproveFlag() {
		return approveFlag;
	}
	public void setApproveFlag(Byte approveFlag) {
		this.approveFlag = approveFlag;
	}
	public Integer getFitnessId() {
		return fitnessId;
	}
	public void setFitnessId(Integer fitnessId) {
		this.fitnessId = fitnessId;
	}
	public String getPatName() {
		return patName;
	}
	
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	public String getFatherName() {
		return fatherName;
	}
	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}
	
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getPurposeOf() {
		return purposeOf;
	}
	public String getSicknessId() {
		return SicknessId;
	}
	public void setSicknessId(String sicknessId) {
		SicknessId = sicknessId;
	}
	public void setPurposeOf(String purposeOf) {
		this.purposeOf = purposeOf;
	}
	public String getMedOfficer() {
		return medOfficer;
	}
	public void setMedOfficer(String medOfficer) {
		this.medOfficer = medOfficer;
	}
	public String getRegNo() {
		return regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Byte getCancelFlag() {
		return cancelFlag;
	}
	public void setCancelFlag(Byte cancelFlag) {
		this.cancelFlag = cancelFlag;
	}
	public String getCancelRemarks() {
		return cancelRemarks;
	}
	public void setCancelRemarks(String cancelRemarks) {
		this.cancelRemarks = cancelRemarks;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Date getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(Date approvedDate) {
		this.approvedDate = approvedDate;
	}
	public String getApprovedDesg() {
		return approvedDesg;
	}
	public void setApprovedDesg(String approvedDesg) {
		this.approvedDesg = approvedDesg;
	}
	
	
	
}
