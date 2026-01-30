package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class PatientClinicalImagesTbl extends ActionForm implements java.io.Serializable  {

	// Fields

	private int patientClinicalImagesId;
	private PatientClinicalRecordTbl patientClinicalRecordTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterDepartmentTbl masterDepartmentTbl; 
	private EmpDetailsTbl empDetailsTbl;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private byte[] clinicalImage;
	private String imageName;
	
	public int getPatientClinicalImagesId() {
		return patientClinicalImagesId;
	}
	public void setPatientClinicalImagesId(int patientClinicalImagesId) {
		this.patientClinicalImagesId = patientClinicalImagesId;
	}
	public PatientClinicalRecordTbl getPatientClinicalRecordTbl() {
		return patientClinicalRecordTbl;
	}
	public void setPatientClinicalRecordTbl(
			PatientClinicalRecordTbl patientClinicalRecordTbl) {
		this.patientClinicalRecordTbl = patientClinicalRecordTbl;
	}
	public byte[] getClinicalImage() {
		return clinicalImage;
	}
	public void setClinicalImage(byte[] clinicalImage) {
		this.clinicalImage = clinicalImage;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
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
	public String getImageName() {
		return imageName;
	}
	public void setImageName(String imageName) {
		this.imageName = imageName;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	
	
}