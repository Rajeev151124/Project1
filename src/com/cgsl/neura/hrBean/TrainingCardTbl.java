package com.cgsl.neura.hrBean;

import java.util.Date;

public class TrainingCardTbl  implements java.io.Serializable {
	
	
	private Integer trainingId;
	private EmployeeProfDetailsTbl employeeProfDetailsTbl;
	private MasterHrDepartmentTbl masterHrDepartmentTbl;
	private MasterDesignationTbl masterDesignationTbl;
	private Date  doj;
	private Date  dot;
	private String timing;
	private String location;
	private String topic;
	private String trainer;
	private String remarks;
	private Date   generatedTime;
	private String generatedBy;
	private Date   generatedDate;
	
	
	public Integer getTrainingId() {
		return trainingId;
	}
	public void setTrainingId(Integer trainingId) {
		this.trainingId = trainingId;
	}
	public EmployeeProfDetailsTbl getEmployeeProfDetailsTbl() {
		return employeeProfDetailsTbl;
	}
	public void setEmployeeProfDetailsTbl(
			EmployeeProfDetailsTbl employeeProfDetailsTbl) {
		this.employeeProfDetailsTbl = employeeProfDetailsTbl;
	}
	public MasterHrDepartmentTbl getMasterHrDepartmentTbl() {
		return masterHrDepartmentTbl;
	}
	public void setMasterHrDepartmentTbl(MasterHrDepartmentTbl masterHrDepartmentTbl) {
		this.masterHrDepartmentTbl = masterHrDepartmentTbl;
	}
	public MasterDesignationTbl getMasterDesignationTbl() {
		return masterDesignationTbl;
	}
	public void setMasterDesignationTbl(MasterDesignationTbl masterDesignationTbl) {
		this.masterDesignationTbl = masterDesignationTbl;
	}
	public Date getDoj() {
		return doj;
	}
	public void setDoj(Date doj) {
		this.doj = doj;
	}
	public Date getDot() {
		return dot;
	}
	public void setDot(Date dot) {
		this.dot = dot;
	}
	public String getTiming() {
		return timing;
	}
	public void setTiming(String timing) {
		this.timing = timing;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getTopic() {
		return topic;
	}
	public void setTopic(String topic) {
		this.topic = topic;
	}
	public String getTrainer() {
		return trainer;
	}
	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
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
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}	
}
