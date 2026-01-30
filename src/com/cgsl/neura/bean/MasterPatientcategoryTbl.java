package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterPatientcategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPatientcategoryTbl extends ActionForm implements java.io.Serializable {

	// Fields  

	private Integer patientCategoryId;
	private String patientCategoryCode;
	private String patientCategoryDesc;
	private Double amount;
	private MsGlAccountSpTbl msGlAccountSpTbl;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	
	// Property accessors
	
	public Integer getPatientCategoryId() {
		return patientCategoryId;
	}
	public void setPatientCategoryId(Integer patientCategoryId) {
		this.patientCategoryId = patientCategoryId;
	}
	public String getPatientCategoryCode() {
		return patientCategoryCode;
	}
	public void setPatientCategoryCode(String patientCategoryCode) {
		this.patientCategoryCode = patientCategoryCode;
	}
	public String getPatientCategoryDesc() {
		return patientCategoryDesc;
	}
	public void setPatientCategoryDesc(String patientCategoryDesc) {
		this.patientCategoryDesc = patientCategoryDesc;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public MsGlAccountSpTbl getMsGlAccountSpTbl() {
		return msGlAccountSpTbl;
	}
	public void setMsGlAccountSpTbl(MsGlAccountSpTbl msGlAccountSpTbl) {
		this.msGlAccountSpTbl = msGlAccountSpTbl;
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