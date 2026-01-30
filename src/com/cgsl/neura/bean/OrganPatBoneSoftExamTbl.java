package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatBoneSoftExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organBoneSoftExamId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String site;
	private String laterality;
	private String size;
	private String typeOfGrowth;
	private String consistency;
	private String margins;
	private String skin;
	private String vascularity;
	private String neurodeficiet;
	private String mobility;
	private String joint;
	private String fracture;	
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	
	public Integer getOrganBoneSoftExamId() {
		return organBoneSoftExamId;
	}
	public void setOrganBoneSoftExamId(Integer organBoneSoftExamId) {
		this.organBoneSoftExamId = organBoneSoftExamId;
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
	public String getSite() {
		return site;
	}
	public void setSite(String site) {
		this.site = site;
	}
	public String getLaterality() {
		return laterality;
	}
	public void setLaterality(String laterality) {
		this.laterality = laterality;
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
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
	public String getMargins() {
		return margins;
	}
	public void setMargins(String margins) {
		this.margins = margins;
	}
	public String getSkin() {
		return skin;
	}
	public void setSkin(String skin) {
		this.skin = skin;
	}
	public String getVascularity() {
		return vascularity;
	}
	public void setVascularity(String vascularity) {
		this.vascularity = vascularity;
	}
	
	public String getNeurodeficiet() {
		return neurodeficiet;
	}
	public void setNeurodeficiet(String neurodeficiet) {
		this.neurodeficiet = neurodeficiet;
	}
	public String getMobility() {
		return mobility;
	}
	public void setMobility(String mobility) {
		this.mobility = mobility;
	}
	public String getJoint() {
		return joint;
	}
	public void setJoint(String joint) {
		this.joint = joint;
	}
	public String getFracture() {
		return fracture;
	}
	public void setFracture(String fracture) {
		this.fracture = fracture;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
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