package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MsMaterialTypeSpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsMaterialTypeSpTbl extends ActionForm{

	// Fields

	private Integer materialTypeSpId;
	private String materialTypeSpDesc;
	
	//new code added
	
	private String materialTypeSpCode;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDate;
	private Date generatedTime;
	
	public String getMaterialTypeSpDesc() {
		return materialTypeSpDesc;
	}
	public void setMaterialTypeSpDesc(String materialTypeSpDesc) {
		this.materialTypeSpDesc = materialTypeSpDesc;
	}
	public String getMaterialTypeSpCode() {
		return materialTypeSpCode;
	}
	public void setMaterialTypeSpCode(String materialTypeSpCode) {
		this.materialTypeSpCode = materialTypeSpCode;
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
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Integer getMaterialTypeSpId() {
		return materialTypeSpId;
	}
	public void setMaterialTypeSpId(Integer materialTypeSpId) {
		this.materialTypeSpId = materialTypeSpId;
	}
	
}