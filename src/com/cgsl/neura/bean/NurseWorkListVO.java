package com.cgsl.neura.bean;

import java.util.Date;

public class NurseWorkListVO {
	//For Nursing Notes
	private String id="";
	private String patientId="";
	private String episodeId="";
	private String firstName="";
	private String lastName;
	private String dob="";
	private String dueInst="";
	private String doneInst="";
	private String noOfEntry="";
	private String instBy="";
	private Date dateNTime;
	private String uom="";
	private String intervel="";
	private String nurseActId="";
	private String userName="";
	private String evaluation="";
	private Date careGiveDate;
	private String instructions="";
	private String routeOfAdm="";
	private String dosage="";
	
	private String materialDesc="";
	private Date careDate;
	private String InstDesc;
	
	public Date getCareGiveDate() {
		return careGiveDate;
	}
	public void setCareGiveDate(Date careGiveDate) {
		this.careGiveDate = careGiveDate;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getDueInst() {
		return dueInst;
	}
	public void setDueInst(String dueInst) {
		this.dueInst = dueInst;
	}
	public String getDoneInst() {
		return doneInst;
	}
	public void setDoneInst(String doneInst) {
		this.doneInst = doneInst;
	}
	public String getNoOfEntry() {
		return noOfEntry;
	}
	public void setNoOfEntry(String noOfEntry) {
		this.noOfEntry = noOfEntry;
	}
	public String getInstBy() {
		return instBy;
	}
	public void setInstBy(String instBy) {
		this.instBy = instBy;
	}
	/*public String getDateNTime() {
		return dateNTime;
	}
	public void setDateNTime(String dateNTime) {
		this.dateNTime = dateNTime;
	}*/
	
	
	public Date getDateNTime() {
		return dateNTime;
	}
	public void setDateNTime(Date dateNTime) {
		this.dateNTime = dateNTime;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getIntervel() {
		return intervel;
	}
	public void setIntervel(String intervel) {
		this.intervel = intervel;
	}
	public String getNurseActId() {
		return nurseActId;
	}
	public void setNurseActId(String nurseActId) {
		this.nurseActId = nurseActId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEvaluation() {
		return evaluation;
	}
	public void setEvaluation(String evaluation) {
		this.evaluation = evaluation;
	}
	public String getInstructions() {
		return instructions;
	}
	public void setInstructions(String instructions) {
		this.instructions = instructions;
	}
	public String getRouteOfAdm() {
		return routeOfAdm;
	}
	public void setRouteOfAdm(String routeOfAdm) {
		this.routeOfAdm = routeOfAdm;
	}
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public String getMaterialDesc() {
		return materialDesc;
	}
	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}
	public Date getCareDate() {
		return careDate;
	}
	public void setCareDate(Date careDate) {
		this.careDate = careDate;
	}
	public String getInstDesc() {
		return InstDesc;
	}
	public void setInstDesc(String instDesc) {
		InstDesc = instDesc;
	}
	
}
