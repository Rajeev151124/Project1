package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;


public class MasterDietGrpTbl extends ActionForm  {
	
	// Fields
	private Integer dietGrpId;
	private String dietGrpDesc;
	private String dietGrpCode;
	//new code
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	
	
	public Integer getDietGrpId() {
		return dietGrpId;
	}
	public void setDietGrpId(Integer dietGrpId) {
		this.dietGrpId = dietGrpId;
	}
	public String getDietGrpDesc() {
		return dietGrpDesc;
	}
	public void setDietGrpDesc(String dietGrpDesc) {
		this.dietGrpDesc = dietGrpDesc;
	}
	public String getDietGrpCode() {
		return dietGrpCode;
	}
	public void setDietGrpCode(String dietGrpCode) {
		this.dietGrpCode = dietGrpCode;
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
	public Date getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(Date updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	
	
	
}