package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientHeadNeckExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organHeadNeckId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private MasterHeadNeckSiteTbl headNeckSiteTbl;
	private MasterHeadNeckSubsiteTbl headNeckSubsiteTbl;
	private String laterily;
	private String headNeckSize;
	private String typeOfGrowth;
	private String consistency;
	private Integer extentOfGrowthMucosa;
	private Integer extentOfGrowthSoftTissue;
	private Integer extentOfGrowthBone;
	private Integer extentOfGrowthSkin;
	private Integer extentOfGrowthMuscle;	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	
	
	public Integer getOrganHeadNeckId() {
		return organHeadNeckId;
	}
	public void setOrganHeadNeckId(Integer organHeadNeckId) {
		this.organHeadNeckId = organHeadNeckId;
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
	
	public String getHeadNeckSize() {
		return headNeckSize;
	}
	public void setHeadNeckSize(String headNeckSize) {
		this.headNeckSize = headNeckSize;
	}
	public String getTypeOfGrowth() {
		return typeOfGrowth;
	}
	public void setTypeOfGrowth(String typeOfGrowth) {
		this.typeOfGrowth = typeOfGrowth;
	}
	public String getConsistency() {
		return consistency;
	}
	public void setConsistency(String consistency) {
		this.consistency = consistency;
	}
	public Integer getExtentOfGrowthMucosa() {
		return extentOfGrowthMucosa;
	}
	public void setExtentOfGrowthMucosa(Integer extentOfGrowthMucosa) {
		this.extentOfGrowthMucosa = extentOfGrowthMucosa;
	}
	public Integer getExtentOfGrowthSoftTissue() {
		return extentOfGrowthSoftTissue;
	}
	public void setExtentOfGrowthSoftTissue(Integer extentOfGrowthSoftTissue) {
		this.extentOfGrowthSoftTissue = extentOfGrowthSoftTissue;
	}
	public Integer getExtentOfGrowthBone() {
		return extentOfGrowthBone;
	}
	public void setExtentOfGrowthBone(Integer extentOfGrowthBone) {
		this.extentOfGrowthBone = extentOfGrowthBone;
	}
	public Integer getExtentOfGrowthSkin() {
		return extentOfGrowthSkin;
	}
	public void setExtentOfGrowthSkin(Integer extentOfGrowthSkin) {
		this.extentOfGrowthSkin = extentOfGrowthSkin;
	}
	public Integer getExtentOfGrowthMuscle() {
		return extentOfGrowthMuscle;
	}
	public void setExtentOfGrowthMuscle(Integer extentOfGrowthMuscle) {
		this.extentOfGrowthMuscle = extentOfGrowthMuscle;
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
	public String getLaterily() {
		return laterily;
	}
	public void setLaterily(String laterily) {
		this.laterily = laterily;
	}
	public MasterHeadNeckSiteTbl getHeadNeckSiteTbl() {
		return headNeckSiteTbl;
	}
	public void setHeadNeckSiteTbl(MasterHeadNeckSiteTbl headNeckSiteTbl) {
		this.headNeckSiteTbl = headNeckSiteTbl;
	}
	public MasterHeadNeckSubsiteTbl getHeadNeckSubsiteTbl() {
		return headNeckSubsiteTbl;
	}
	public void setHeadNeckSubsiteTbl(MasterHeadNeckSubsiteTbl headNeckSubsiteTbl) {
		this.headNeckSubsiteTbl = headNeckSubsiteTbl;
	}
	
	
	
	
	
	
	
	
	
}