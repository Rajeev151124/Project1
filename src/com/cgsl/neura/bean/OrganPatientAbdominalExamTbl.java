package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientAbdominalExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organAbdominalExamId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private Integer hepatomegaly;	
	private String hepatomegalySize;
	private String hepatomegalyRemarks;
	private Integer splenomegaly;
	private String splenomegalySize;
	private String splenomegalyRemarks;
	private Integer ascites;
	
	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganAbdominalExamId() {
		return organAbdominalExamId;
	}
	public void setOrganAbdominalExamId(Integer organAbdominalExamId) {
		this.organAbdominalExamId = organAbdominalExamId;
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
	public Integer getHepatomegaly() {
		return hepatomegaly;
	}
	public void setHepatomegaly(Integer hepatomegaly) {
		this.hepatomegaly = hepatomegaly;
	}
	public String getHepatomegalySize() {
		return hepatomegalySize;
	}
	public void setHepatomegalySize(String hepatomegalySize) {
		this.hepatomegalySize = hepatomegalySize;
	}
	public String getHepatomegalyRemarks() {
		return hepatomegalyRemarks;
	}
	public void setHepatomegalyRemarks(String hepatomegalyRemarks) {
		this.hepatomegalyRemarks = hepatomegalyRemarks;
	}
	public Integer getSplenomegaly() {
		return splenomegaly;
	}
	public void setSplenomegaly(Integer splenomegaly) {
		this.splenomegaly = splenomegaly;
	}
	public String getSplenomegalySize() {
		return splenomegalySize;
	}
	public void setSplenomegalySize(String splenomegalySize) {
		this.splenomegalySize = splenomegalySize;
	}
	public String getSplenomegalyRemarks() {
		return splenomegalyRemarks;
	}
	public void setSplenomegalyRemarks(String splenomegalyRemarks) {
		this.splenomegalyRemarks = splenomegalyRemarks;
	}
	public Integer getAscites() {
		return ascites;
	}
	public void setAscites(Integer ascites) {
		this.ascites = ascites;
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
	
	
	
	
	
}
	
	
	
	
	
	
