package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class HealthRegisterDetailsTbl extends ActionForm{
	//health register columns
	private Integer HealthRegisterId;
	private String wkrName;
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
	private String department;
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	private String consName;
	private String age;
	private String gender;
	private Date depw;
	private Date distransferDate;
	private String distransfer;
	private String jobNature;
	private String rawMaterials;
	private Date medExamDate;
	private String result;
	private String signSymtoms;
	private String testResults;
	private String reason;
	private String fitWork;
	private Date resDate;
	private String generatedBy;
	private Date generatedDate; 
	private Date generatedTime;
	private Integer locationId;
	
	
	
	
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public String getFitduty() {
		return fitduty;
	}
	public void setFitduty(String fitduty) {
		this.fitduty = fitduty;
	}
	private String fitduty;
	
	public Integer getHealthRegisterId() {
		return HealthRegisterId;
	}
	public void setHealthRegisterId(Integer healthRegisterId) {
		HealthRegisterId = healthRegisterId;
	}
	public String getWkrName() {
		return wkrName;
	}
	public void setWkrName(String wkrName) {
		this.wkrName = wkrName;
	}
	public String getConsName() {
		return consName;
	}
	public void setConsName(String consName) {
		this.consName = consName;
	}
	
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Date getDepw() {
		return depw;
	}
	public void setDepw(Date depw) {
		this.depw = depw;
	}
	public Date getDistransferDate() {
		return distransferDate;
	}
	public void setDistransferDate(Date distransferDate) {
		this.distransferDate = distransferDate;
	}
	public String getDistransfer() {
		return distransfer;
	}
	public void setDistransfer(String distransfer) {
		this.distransfer = distransfer;
	}
	public String getJobNature() {
		return jobNature;
	}
	public void setJobNature(String jobNature) {
		this.jobNature = jobNature;
	}
	public String getRawMaterials() {
		return rawMaterials;
	}
	public void setRawMaterials(String rawMaterials) {
		this.rawMaterials = rawMaterials;
	}
	public Date getMedExamDate() {
		return medExamDate;
	}
	public void setMedExamDate(Date medExamDate) {
		this.medExamDate = medExamDate;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public String getSignSymtoms() {
		return signSymtoms;
	}
	public void setSignSymtoms(String signSymtoms) {
		this.signSymtoms = signSymtoms;
	}
	public String getTestResults() {
		return testResults;
	}
	public void setTestResults(String testResults) {
		this.testResults = testResults;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getFitWork() {
		return fitWork;
	}
	public void setFitWork(String fitWork) {
		this.fitWork = fitWork;
	}
	public Date getResDate() {
		return resDate;
	}
	public void setResDate(Date resDate) {
		this.resDate = resDate;
	}
}
