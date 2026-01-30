package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class SickLeaveCertificateTbl extends ActionForm{
	
	
	//sick leave certificate fields
	private String slcId;
	private MasterLocationTbl masterLocationTbl;
	private String employeeId;
	private String episodeId;
	private Date date;
	private String patName;
	private String disease;
	private Date sickLeaveFrom;
	private Date sickLeaveTo;
	private Date resumeFrom;
	private String age;
	private Integer restFor;
	private String updatedBy;
	private String status;
	private String remarks;
	private String doctorName;
	private Byte fitnessFlag;
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	private String designation;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Byte cancelFlag;
	private String cancelRemarks;
	
	
	
	public Byte getFitnessFlag() {
		return fitnessFlag;
	}
	public void setFitnessFlag(Byte fitnessFlag) {
		this.fitnessFlag = fitnessFlag;
	}
	public String getSlcId() {
		return slcId;
	}
	public void setSlcId(String slcId) {
		this.slcId = slcId;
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
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getPatName() {
		return patName;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public Date getSickLeaveFrom() {
		return sickLeaveFrom;
	}
	public void setSickLeaveFrom(Date sickLeaveFrom) {
		this.sickLeaveFrom = sickLeaveFrom;
	}
	public Date getSickLeaveTo() {
		return sickLeaveTo;
	}
	public void setSickLeaveTo(Date sickLeaveTo) {
		this.sickLeaveTo = sickLeaveTo;
	}
	public Date getResumeFrom() {
		return resumeFrom;
	}
	public void setResumeFrom(Date resumeFrom) {
		this.resumeFrom = resumeFrom;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public Integer getRestFor() {
		return restFor;
	}
	public void setRestFor(Integer restFor) {
		this.restFor = restFor;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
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
	
}
