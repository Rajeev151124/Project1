package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientRectalBimanualExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organRectalBimanualExam;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String rightSide;	
	private String leftSide;
	private String rectoVaginalSeptum;
	private String figoStage;

	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganRectalBimanualExam() {
		return organRectalBimanualExam;
	}
	public void setOrganRectalBimanualExam(Integer organRectalBimanualExam) {
		this.organRectalBimanualExam = organRectalBimanualExam;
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
	public String getRightSide() {
		return rightSide;
	}
	public void setRightSide(String rightSide) {
		this.rightSide = rightSide;
	}
	public String getLeftSide() {
		return leftSide;
	}
	public void setLeftSide(String leftSide) {
		this.leftSide = leftSide;
	}
	public String getRectoVaginalSeptum() {
		return rectoVaginalSeptum;
	}
	public void setRectoVaginalSeptum(String rectoVaginalSeptum) {
		this.rectoVaginalSeptum = rectoVaginalSeptum;
	}
	public String getFigoStage() {
		return figoStage;
	}
	public void setFigoStage(String figoStage) {
		this.figoStage = figoStage;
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
	
	
	
	
	
	
