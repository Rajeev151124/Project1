package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterMaterialGroupSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterMaterialGroupSpTbl extends ActionForm implements java.io.Serializable {

	private Long materialGroupSpId;
	private String materialGroupSpDesc;
	private String materialGroupSpCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	private ReturnedServiceDrugsItemTbl returnedServiceDrugsItemTbl ;
	
	
	public ReturnedServiceDrugsItemTbl getReturnedServiceDrugsItemTbl() {
		return returnedServiceDrugsItemTbl;
	}
	public void setReturnedServiceDrugsItemTbl(
			ReturnedServiceDrugsItemTbl returnedServiceDrugsItemTbl) {
		this.returnedServiceDrugsItemTbl = returnedServiceDrugsItemTbl;
	}
	public Long getMaterialGroupSpId() {
		return materialGroupSpId;
	}
	public void setMaterialGroupSpId(Long materialGroupSpId) {
		this.materialGroupSpId = materialGroupSpId;
	}
	public String getMaterialGroupSpDesc() {
		return materialGroupSpDesc;
	}
	public void setMaterialGroupSpDesc(String materialGroupSpDesc) {
		this.materialGroupSpDesc = materialGroupSpDesc;
	}
	public String getMaterialGroupSpCode() {
		return materialGroupSpCode;
	}
	public void setMaterialGroupSpCode(String materialGroupSpCode) {
		this.materialGroupSpCode = materialGroupSpCode;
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
