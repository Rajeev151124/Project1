package com.cgsl.neura.bean;


import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterCheifComplaintsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterParameterValuesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer parameterId;
	private String parameterDesc;
	private Integer parameterValue;
	private String parameterStatus;
	private MasterLocationTbl masterLocationTbl;
	private String generatedBy;
	private String company;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDate;
	
	
	
	
	
	public Integer getParameterId() {
		return parameterId;
	}
	public void setParameterId(Integer parameterId) {
		this.parameterId = parameterId;
	}
	public String getParameterDesc() {
		return parameterDesc;
	}
	public void setParameterDesc(String parameterDesc) {
		this.parameterDesc = parameterDesc;
	}
	public Integer getParameterValue() {
		return parameterValue;
	}
	public void setParameterValue(Integer parameterValue) {
		this.parameterValue = parameterValue;
	}
	public String getParameterStatus() {
		return parameterStatus;
	}
	public void setParameterStatus(String parameterStatus) {
		this.parameterStatus = parameterStatus;
	}
	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}
	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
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
	

	// Property accessors
	


}