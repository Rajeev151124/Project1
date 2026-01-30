package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * AtidhiDetailsTbl entity. @author MyEclipse Persistence Tools
 */

public class OrganPatObstetricHistoryTbl extends ActionForm{

	// Fields

	private Integer patientobstetrichistoryid;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;	
	private String gravida;
	private String para;
	private Integer abortions;
	private Integer children;
	private String pregnant;
	private String lactating;
	
	private Integer ageatfirstdelivery;
	private Integer ageatlastdelivery;
	private String breastfeeding;
	private Integer duration;
	private String molarpregnancy;
	
	private String generatedBy;
	private Date generatedTime;
	private String updatedBy;
	private Date updatedTime;
	private String durationUom;
	public Integer getPatientobstetrichistoryid() {
		return patientobstetrichistoryid;
	}
	public void setPatientobstetrichistoryid(Integer patientobstetrichistoryid) {
		this.patientobstetrichistoryid = patientobstetrichistoryid;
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
	public String getGravida() {
		return gravida;
	}
	public void setGravida(String gravida) {
		this.gravida = gravida;
	}
	public String getPara() {
		return para;
	}
	public void setPara(String para) {
		this.para = para;
	}
	public Integer getAbortions() {
		return abortions;
	}
	public void setAbortions(Integer abortions) {
		this.abortions = abortions;
	}
	public Integer getChildren() {
		return children;
	}
	public void setChildren(Integer children) {
		this.children = children;
	}
	public String getPregnant() {
		return pregnant;
	}
	public void setPregnant(String pregnant) {
		this.pregnant = pregnant;
	}
	public String getLactating() {
		return lactating;
	}
	public void setLactating(String lactating) {
		this.lactating = lactating;
	}
	public Integer getAgeatfirstdelivery() {
		return ageatfirstdelivery;
	}
	public void setAgeatfirstdelivery(Integer ageatfirstdelivery) {
		this.ageatfirstdelivery = ageatfirstdelivery;
	}
	public Integer getAgeatlastdelivery() {
		return ageatlastdelivery;
	}
	public void setAgeatlastdelivery(Integer ageatlastdelivery) {
		this.ageatlastdelivery = ageatlastdelivery;
	}
	public String getBreastfeeding() {
		return breastfeeding;
	}
	public void setBreastfeeding(String breastfeeding) {
		this.breastfeeding = breastfeeding;
	}
	public Integer getDuration() {
		return duration;
	}
	public void setDuration(Integer duration) {
		this.duration = duration;
	}
	public String getMolarpregnancy() {
		return molarpregnancy;
	}
	public void setMolarpregnancy(String molarpregnancy) {
		this.molarpregnancy = molarpregnancy;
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
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getDurationUom() {
		return durationUom;
	}
	public void setDurationUom(String durationUom) {
		this.durationUom = durationUom;
	}
	
	
	
	
	
}