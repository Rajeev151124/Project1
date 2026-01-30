package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialGroupSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MOServiceMapCodeMasterTbl extends ActionForm implements java.io.Serializable {
    
	private Integer moServiceMapCodeId;
	private String serviceCategoryMapCode;
	private String serviceCategoryDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDate;
	
	public Integer getmoServiceMapCodeId() {
		return moServiceMapCodeId;
	}
	public void setmoServiceMapCodeId(Integer moServiceMapCodeId) {
		this.moServiceMapCodeId = moServiceMapCodeId;
	}
	public String getServiceCategoryMapCode() {
		return serviceCategoryMapCode;
	}
	public void setServiceCategoryMapCode(String serviceCategoryMapCode) {
		this.serviceCategoryMapCode = serviceCategoryMapCode;
	}
	public String getServiceCategoryDesc() {
		return serviceCategoryDesc;
	}
	public void setServiceCategoryDesc(String serviceCategoryDesc) {
		this.serviceCategoryDesc = serviceCategoryDesc;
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
