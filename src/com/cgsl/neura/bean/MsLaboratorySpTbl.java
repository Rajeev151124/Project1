package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MsLaboratorySpTbl entity. @author MyEclipse Persistence Tools
 */

public class MsLaboratorySpTbl extends ActionForm {

	// Fields

	private Long laboratorySpId;
	private String laboratorySpDesc;
	private String laboratorySpCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;

	
	public Long getLaboratorySpId() {
		return laboratorySpId;
	}

	public void setLaboratorySpId(Long laboratorySpId) {
		this.laboratorySpId = laboratorySpId;
	}

	public String getLaboratorySpDesc() {
		return laboratorySpDesc;
	}

	public void setLaboratorySpDesc(String laboratorySpDesc) {
		this.laboratorySpDesc = laboratorySpDesc;
	}

	public String getLaboratorySpCode() {
		return laboratorySpCode;
	}

	public void setLaboratorySpCode(String laboratorySpCode) {
		this.laboratorySpCode = laboratorySpCode;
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

	public Date getGeneratedTime() {
		return generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
  public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	
}