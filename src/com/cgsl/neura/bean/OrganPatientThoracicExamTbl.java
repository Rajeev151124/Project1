package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientThoracicExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organThoracicId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String 	thoracicExamSite;
	private String laterality;	
	private String size;
	private String lesion;
	private String consistency;
	private String extentOfLesion;
	private String svco;
	private String pleuralEffusion;
	private String pericardialEffusion;
	private String othersSites;	
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganThoracicId() {
		return organThoracicId;
	}
	public void setOrganThoracicId(Integer organThoracicId) {
		this.organThoracicId = organThoracicId;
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
	public String getThoracicExamSite() {
		return thoracicExamSite;
	}
	public void setThoracicExamSite(String thoracicExamSite) {
		this.thoracicExamSite = thoracicExamSite;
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
	public String getLesion() {
		return lesion;
	}
	public void setLesion(String lesion) {
		this.lesion = lesion;
	}
	public String getConsistency() {
		return consistency;
	}
	public void setConsistency(String consistency) {
		this.consistency = consistency;
	}
	public String getExtentOfLesion() {
		return extentOfLesion;
	}
	public void setExtentOfLesion(String extentOfLesion) {
		this.extentOfLesion = extentOfLesion;
	}
	public String getSvco() {
		return svco;
	}
	public void setSvco(String svco) {
		this.svco = svco;
	}
	public String getPleuralEffusion() {
		return pleuralEffusion;
	}
	public void setPleuralEffusion(String pleuralEffusion) {
		this.pleuralEffusion = pleuralEffusion;
	}
	public String getPericardialEffusion() {
		return pericardialEffusion;
	}
	public void setPericardialEffusion(String pericardialEffusion) {
		this.pericardialEffusion = pericardialEffusion;
	}
	public String getOthersSites() {
		return othersSites;
	}
	public void setOthersSites(String othersSites) {
		this.othersSites = othersSites;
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