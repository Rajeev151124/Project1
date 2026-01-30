package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;


public class MasterPatientSourceTbl extends ActionForm implements java.io.Serializable {
	
	// Fields
	private Integer patientSourceId;
	private String patientSourceDesc;
	private String patientSourceCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDate;
	
	public Integer getPatientSourceId() {
		return patientSourceId;
	}
	public void setPatientSourceId(Integer patientSourceId) {
		this.patientSourceId = patientSourceId;
	}
	public String getPatientSourceDesc() {
		return patientSourceDesc;
	}
	public void setPatientSourceDesc(String patientSourceDesc) {
		this.patientSourceDesc = patientSourceDesc;
	}
	public String getPatientSourceCode() {
		return patientSourceCode;
	}
	public void setPatientSourceCode(String patientSourceCode) {
		this.patientSourceCode = patientSourceCode;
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
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	
}