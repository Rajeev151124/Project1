package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class OrganDiagCancerOutsideTbl extends ActionForm implements java.io.Serializable{
	private int organdiaId;
	private PatientDetailsTbl patientDetailsTbl;
	private PatientInitialAssesmentTbl patientInitialAssesmentTbl;
	private String investigation;
	private String impression;
	private String HospitalLaboratory;
	private String description;
	private Date diagcancerdate;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	
	
	
	public int getOrgandiaId() {
		return organdiaId;
	}
	public void setOrgandiaId(int organdiaId) {
		this.organdiaId = organdiaId;
	}
	
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public String getInvestigation() {
		return investigation;
	}
	public void setInvestigation(String investigation) {
		this.investigation = investigation;
	}
	public String getImpression() {
		return impression;
	}
	public void setImpression(String impression) {
		this.impression = impression;
	}
	public String getHospitalLaboratory() {
		return HospitalLaboratory;
	}
	public void setHospitalLaboratory(String hospitalLaboratory) {
		HospitalLaboratory = hospitalLaboratory;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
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
	public Date getDiagcancerdate() {
		return diagcancerdate;
	}
	public void setDiagcancerdate(Date diagcancerdate) {
		this.diagcancerdate = diagcancerdate;
	}
	public PatientInitialAssesmentTbl getPatientInitialAssesmentTbl() {
		return patientInitialAssesmentTbl;
	}
	public void setPatientInitialAssesmentTbl(
			PatientInitialAssesmentTbl patientInitialAssesmentTbl) {
		this.patientInitialAssesmentTbl = patientInitialAssesmentTbl;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	
	
	
}
