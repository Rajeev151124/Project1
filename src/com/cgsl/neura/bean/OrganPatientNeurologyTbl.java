package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientNeurologyTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organNeurologyId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String gCS;
	private String cranialNervesExamination;
	private String upperLimbs;
	private String lowerLimbs;
	private String biceps;
	private String triceps;
	private String kneeJoint;
	private String ankleJoint;
	private String plantar;
	private String sensoryExamination;
	private String cerebellarExamination;
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganNeurologyId() {
		return organNeurologyId;
	}
	public void setOrganNeurologyId(Integer organNeurologyId) {
		this.organNeurologyId = organNeurologyId;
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
	public String getgCS() {
		return gCS;
	}
	public void setgCS(String gCS) {
		this.gCS = gCS;
	}
	public String getCranialNervesExamination() {
		return cranialNervesExamination;
	}
	public void setCranialNervesExamination(String cranialNervesExamination) {
		this.cranialNervesExamination = cranialNervesExamination;
	}
	public String getUpperLimbs() {
		return upperLimbs;
	}
	public void setUpperLimbs(String upperLimbs) {
		this.upperLimbs = upperLimbs;
	}
	public String getLowerLimbs() {
		return lowerLimbs;
	}
	public void setLowerLimbs(String lowerLimbs) {
		this.lowerLimbs = lowerLimbs;
	}
	public String getBiceps() {
		return biceps;
	}
	public void setBiceps(String biceps) {
		this.biceps = biceps;
	}
	public String getTriceps() {
		return triceps;
	}
	public void setTriceps(String triceps) {
		this.triceps = triceps;
	}
	public String getKneeJoint() {
		return kneeJoint;
	}
	public void setKneeJoint(String kneeJoint) {
		this.kneeJoint = kneeJoint;
	}
	public String getAnkleJoint() {
		return ankleJoint;
	}
	public void setAnkleJoint(String ankleJoint) {
		this.ankleJoint = ankleJoint;
	}
	public String getPlantar() {
		return plantar;
	}
	public void setPlantar(String plantar) {
		this.plantar = plantar;
	}
	public String getSensoryExamination() {
		return sensoryExamination;
	}
	public void setSensoryExamination(String sensoryExamination) {
		this.sensoryExamination = sensoryExamination;
	}
	public String getCerebellarExamination() {
		return cerebellarExamination;
	}
	public void setCerebellarExamination(String cerebellarExamination) {
		this.cerebellarExamination = cerebellarExamination;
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