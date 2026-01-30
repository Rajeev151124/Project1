package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class FileAvailableLocationTbl extends ActionForm implements java.io.Serializable{
	private Integer fileAvailableId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterFileLocationTbl masterFileLocationTbl;
	private String generatedBy;
	private Date generatedDate;
    private String transferCheck;
	
	public String getTransferCheck() {
		return transferCheck;
	}
	public void setTransferCheck(String transferCheck) {
		this.transferCheck = transferCheck;
	}
	public Integer getFileAvailableId() {
		return fileAvailableId;
	}
	public void setFileAvailableId(Integer fileAvailableId) {
		this.fileAvailableId = fileAvailableId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public MasterFileLocationTbl getMasterFileLocationTbl() {
		return masterFileLocationTbl;
	}
	public void setMasterFileLocationTbl(MasterFileLocationTbl masterFileLocationTbl) {
		this.masterFileLocationTbl = masterFileLocationTbl;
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
	
	
}
