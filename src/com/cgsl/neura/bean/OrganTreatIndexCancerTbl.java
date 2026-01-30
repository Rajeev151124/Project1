package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganTreatIndexCancerTbl extends ActionForm implements java.io.Serializable{
	private int organTreatId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;
	private String surgery;
	private String radiotherapy;
	private String others1;
	private int others2;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private String surgerydesc;
	
	public int getOrganTreatId() {
		return organTreatId;
	}
	public void setOrganTreatId(int organTreatId) {
		this.organTreatId = organTreatId;
	}
	
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public String getSurgery() {
		return surgery;
	}
	public void setSurgery(String surgery) {
		this.surgery = surgery;
	}
	public String getRadiotherapy() {
		return radiotherapy;
	}
	public void setRadiotherapy(String radiotherapy) {
		this.radiotherapy = radiotherapy;
	}
	public String getOthers1() {
		return others1;
	}
	public void setOthers1(String others1) {
		this.others1 = others1;
	}
	public int getOthers2() {
		return others2;
	}
	public void setOthers2(int others2) {
		this.others2 = others2;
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
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getSurgerydesc() {
		return surgerydesc;
	}
	public void setSurgerydesc(String surgerydesc) {
		this.surgerydesc = surgerydesc;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	
	
	
	
	
}
