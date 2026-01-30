package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatAbdomenSpeciExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organAbdomenSpeciExamId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String lumpQuadrant;	
	private String size;
	private String natureOfLump;
	private String tenderness;
	private String consistency;
	private String nodalleval;
	private String mobility;
	private String others;
	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganAbdomenSpeciExamId() {
		return organAbdomenSpeciExamId;
	}
	public void setOrganAbdomenSpeciExamId(Integer organAbdomenSpeciExamId) {
		this.organAbdomenSpeciExamId = organAbdomenSpeciExamId;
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
	public String getLumpQuadrant() {
		return lumpQuadrant;
	}
	public void setLumpQuadrant(String lumpQuadrant) {
		this.lumpQuadrant = lumpQuadrant;
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public String getNatureOfLump() {
		return natureOfLump;
	}
	public void setNatureOfLump(String natureOfLump) {
		this.natureOfLump = natureOfLump;
	}
	public String getTenderness() {
		return tenderness;
	}
	public void setTenderness(String tenderness) {
		this.tenderness = tenderness;
	}
	public String getConsistency() {
		return consistency;
	}
	public void setConsistency(String consistency) {
		this.consistency = consistency;
	}
	public String getNodalleval() {
		return nodalleval;
	}
	public void setNodalleval(String nodalleval) {
		this.nodalleval = nodalleval;
	}
	public String getMobility() {
		return mobility;
	}
	public void setMobility(String mobility) {
		this.mobility = mobility;
	}
	public String getOthers() {
		return others;
	}
	public void setOthers(String others) {
		this.others = others;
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
	
	
	
	
	
	
