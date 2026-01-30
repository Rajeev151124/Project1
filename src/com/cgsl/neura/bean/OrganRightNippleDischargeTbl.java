package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganRightNippleDischargeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer rightNippleId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private Integer serous;
	private Integer grumous;
	private Integer bloodStained;
	private Integer single;
	private Integer multiple;
	private String singleRemarks;
	private String organfree;
	private String retracted;
	private String pagets;
	private String infiltrated;
	private String nippleareolarcomplex;
	
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	private String multipleRemarks;
	
	public Integer getRightNippleId() {
		return rightNippleId;
	}
	public void setRightNippleId(Integer rightNippleId) {
		this.rightNippleId = rightNippleId;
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
	public Integer getSerous() {
		return serous;
	}
	public void setSerous(Integer serous) {
		this.serous = serous;
	}
	public Integer getGrumous() {
		return grumous;
	}
	public void setGrumous(Integer grumous) {
		this.grumous = grumous;
	}
	public Integer getBloodStained() {
		return bloodStained;
	}
	public void setBloodStained(Integer bloodStained) {
		this.bloodStained = bloodStained;
	}
	public Integer getSingle() {
		return single;
	}
	public void setSingle(Integer single) {
		this.single = single;
	}
	public Integer getMultiple() {
		return multiple;
	}
	public void setMultiple(Integer multiple) {
		this.multiple = multiple;
	}
	public String getSingleRemarks() {
		return singleRemarks;
	}
	public void setSingleRemarks(String singleRemarks) {
		this.singleRemarks = singleRemarks;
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
	public String getOrganfree() {
		return organfree;
	}
	public void setOrganfree(String organfree) {
		this.organfree = organfree;
	}
	public String getRetracted() {
		return retracted;
	}
	public void setRetracted(String retracted) {
		this.retracted = retracted;
	}
	public String getPagets() {
		return pagets;
	}
	public void setPagets(String pagets) {
		this.pagets = pagets;
	}
	public String getInfiltrated() {
		return infiltrated;
	}
	public void setInfiltrated(String infiltrated) {
		this.infiltrated = infiltrated;
	}
	public String getNippleareolarcomplex() {
		return nippleareolarcomplex;
	}
	public void setNippleareolarcomplex(String nippleareolarcomplex) {
		this.nippleareolarcomplex = nippleareolarcomplex;
	}
	public String getMultipleRemarks() {
		return multipleRemarks;
	}
	public void setMultipleRemarks(String multipleRemarks) {
		this.multipleRemarks = multipleRemarks;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}