package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterSpecimenSpTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterSpecimenSpTbl extends ActionForm {

	// Fields

	private Long specimenSpId;
	private String specimenSpDesc;
	private String specimenSpCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDatetime;
	

	// Property accessors

	public Long getSpecimenSpId() {
		return this.specimenSpId;
	}

	public void setSpecimenSpId(Long specimenSpId) {
		this.specimenSpId = specimenSpId;
	}

	public String getSpecimenSpDesc() {
		return this.specimenSpDesc;
	}

	public void setSpecimenSpDesc(String specimenSpDesc) {
		this.specimenSpDesc = specimenSpDesc;
	}

	public String getSpecimenSpCode() {
		return this.specimenSpCode;
	}

	public void setSpecimenSpCode(String specimenSpCode) {
		this.specimenSpCode = specimenSpCode;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public String getUpdatedBy() {
		return this.updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getUpdatedDatetime() {
		return this.updatedDatetime;
	}

	public void setUpdatedDatetime(Date updatedDatetime) {
		this.updatedDatetime = updatedDatetime;
	}
 

}