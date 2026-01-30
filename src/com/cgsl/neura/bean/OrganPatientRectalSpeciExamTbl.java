package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientRectalSpeciExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organRectalSpeciExamId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String typeOfGrowth;	
	private String distanceFromAnalVerge;
	private String extentOfGrowth;
	private String involvement;
	private String mobility;
	private String analTone;
	private String others;
	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganRectalSpeciExamId() {
		return organRectalSpeciExamId;
	}
	public void setOrganRectalSpeciExamId(Integer organRectalSpeciExamId) {
		this.organRectalSpeciExamId = organRectalSpeciExamId;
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
	public String getTypeOfGrowth() {
		return typeOfGrowth;
	}
	public void setTypeOfGrowth(String typeOfGrowth) {
		this.typeOfGrowth = typeOfGrowth;
	}
	public String getDistanceFromAnalVerge() {
		return distanceFromAnalVerge;
	}
	public void setDistanceFromAnalVerge(String distanceFromAnalVerge) {
		this.distanceFromAnalVerge = distanceFromAnalVerge;
	}
	public String getExtentOfGrowth() {
		return extentOfGrowth;
	}
	public void setExtentOfGrowth(String extentOfGrowth) {
		this.extentOfGrowth = extentOfGrowth;
	}
	public String getInvolvement() {
		return involvement;
	}
	public void setInvolvement(String involvement) {
		this.involvement = involvement;
	}
	public String getMobility() {
		return mobility;
	}
	public void setMobility(String mobility) {
		this.mobility = mobility;
	}
	public String getAnalTone() {
		return analTone;
	}
	public void setAnalTone(String analTone) {
		this.analTone = analTone;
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
	
	
	
	
	
	
