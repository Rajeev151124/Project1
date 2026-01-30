package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OrganPatientGenitalExamTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organGenitalExamId;	
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String vulva;	
	private String pervaginal;
	private String perspeculam;
	private String growth;
	private String fornices;
	private String vaginalInvolvement;
	private String others;
	
	private Date generatedTime;
	private String generatedBy;
	private String updatedBy;
	private Date updatedTime;
	public Integer getOrganGenitalExamId() {
		return organGenitalExamId;
	}
	public void setOrganGenitalExamId(Integer organGenitalExamId) {
		this.organGenitalExamId = organGenitalExamId;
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
	public String getVulva() {
		return vulva;
	}
	public void setVulva(String vulva) {
		this.vulva = vulva;
	}
	public String getPervaginal() {
		return pervaginal;
	}
	public void setPervaginal(String pervaginal) {
		this.pervaginal = pervaginal;
	}
	public String getPerspeculam() {
		return perspeculam;
	}
	public void setPerspeculam(String perspeculam) {
		this.perspeculam = perspeculam;
	}
	public String getGrowth() {
		return growth;
	}
	public void setGrowth(String growth) {
		this.growth = growth;
	}
	public String getFornices() {
		return fornices;
	}
	public void setFornices(String fornices) {
		this.fornices = fornices;
	}
	public String getVaginalInvolvement() {
		return vaginalInvolvement;
	}
	public void setVaginalInvolvement(String vaginalInvolvement) {
		this.vaginalInvolvement = vaginalInvolvement;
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
	
	
	
	
	
	
