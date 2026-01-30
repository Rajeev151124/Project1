package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * FavouriteDrugsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class MonthlyMedicineForPatientTbl extends ActionForm implements java.io.Serializable {

	// Fields
	private Long monthlyMedPatId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String dosages;
	private String dosageQty;
	private String duration;
	private String durationUom;
	private String dosagePerid;
	private String medInsts;
	private String route;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	
	
	
	public Long getMonthlyMedPatId() {
		return monthlyMedPatId;
	}
	public void setMonthlyMedPatId(Long monthlyMedPatId) {
		this.monthlyMedPatId = monthlyMedPatId;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public String getDosages() {
		return dosages;
	}
	public void setDosages(String dosages) {
		this.dosages = dosages;
	}
	public String getDosageQty() {
		return dosageQty;
	}
	public void setDosageQty(String dosageQty) {
		this.dosageQty = dosageQty;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public String getDurationUom() {
		return durationUom;
	}
	public void setDurationUom(String durationUom) {
		this.durationUom = durationUom;
	}
	public String getDosagePerid() {
		return dosagePerid;
	}
	public void setDosagePerid(String dosagePerid) {
		this.dosagePerid = dosagePerid;
	}
	public String getMedInsts() {
		return medInsts;
	}
	public void setMedInsts(String medInsts) {
		this.medInsts = medInsts;
	}
	public String getRoute() {
		return route;
	}
	public void setRoute(String route) {
		this.route = route;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	
}