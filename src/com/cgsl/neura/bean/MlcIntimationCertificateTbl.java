package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class MlcIntimationCertificateTbl extends ActionForm{
	private Integer mlcId;
	private String employeeId;
	private MasterLocationTbl masterLocationTbl;
	private Date deathDate;
	private Date deathTime;
	private String patName;
	private String age;
	private String reason;
	
	//saisagar code start
	private String policeStation;
	public String getPoliceStation() {
		return policeStation;
	}
	public void setPoliceStation(String policeStation) {
		this.policeStation = policeStation;
	}
	public String getSrNo() {
		return srNo;
	}
	public void setSrNo(String srNo) {
		this.srNo = srNo;
	}
	public String getHospBy() {
		return hospBy;
	}
	public void setHospBy(String hospBy) {
		this.hospBy = hospBy;
	}
	public String getAt() {
		return at;
	}
	public void setAt(String at) {
		this.at = at;
	}
	public String getHoursOn() {
		return hoursOn;
	}
	public void setHoursOn(String hoursOn) {
		this.hoursOn = hoursOn;
	}
	public String getPatAdmit() {
		return patAdmit;
	}
	public void setPatAdmit(String patAdmit) {
		this.patAdmit = patAdmit;
	}
	public String getBriefHistory() {
		return briefHistory;
	}
	public void setBriefHistory(String briefHistory) {
		this.briefHistory = briefHistory;
	}
	public String getWoundDesc() {
		return woundDesc;
	}
	public void setWoundDesc(String woundDesc) {
		this.woundDesc = woundDesc;
	}
	private String srNo;
	private String hospBy;
	private String at;
	private String hoursOn;
	private String patAdmit;
	private String briefHistory;
	private String woundDesc;
	
	//saisagar code end
	
	public Integer getMlcId() {
		return mlcId;
	}
	public void setMlcId(Integer mlcId) {
		this.mlcId = mlcId;
	}
	public String getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}
	public Date getDeathDate() {
		return deathDate;
	}
	public void setDeathDate(Date deathDate) {
		this.deathDate = deathDate;
	}
	public Date getDeathTime() {
		return deathTime;
	}
	public void setDeathTime(Date deathTime) {
		this.deathTime = deathTime;
	}
	public String getPatName() {
		return patName;
	}
	public void setPatName(String patName) {
		this.patName = patName;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getWardTo() {
		return wardTo;
	}
	public void setWardTo(String wardTo) {
		this.wardTo = wardTo;
	}
	public String getSufferingWith() {
		return sufferingWith;
	}
	public void setSufferingWith(String sufferingWith) {
		this.sufferingWith = sufferingWith;
	}
	public String getExpiredAt() {
		return expiredAt;
	}
	public void setExpiredAt(String expiredAt) {
		this.expiredAt = expiredAt;
	}
	public Date getExpiredDate() {
		return expiredDate;
	}
	public void setExpiredDate(Date expiredDate) {
		this.expiredDate = expiredDate;
	}
	private String wardTo;
	private String sufferingWith;
	private String expiredAt;
	private Date expiredDate;
	private String generatedBy;
	private Date generatedDate;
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
	private Date generatedTime;
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

}
