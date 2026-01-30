package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class MasterHsnGroupTbl extends ActionForm{
	
	
	private Integer hsnGrpId;
	private String hsnGrpCode;
	private String hsnGrpDesc;
	
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDateTime;
	private Date generatedTime;
	
	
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
	

	public Integer getHsnGrpId() {
		return hsnGrpId;
	}
	public void setHsnGrpId(Integer hsnGrpId) {
		this.hsnGrpId = hsnGrpId;
	}
	public String getHsnGrpCode() {
		return hsnGrpCode;
	}
	public void setHsnGrpCode(String hsnGrpCode) {
		this.hsnGrpCode = hsnGrpCode;
	}
	public String getHsnGrpDesc() {
		return hsnGrpDesc;
	}
	public void setHsnGrpDesc(String hsnGrpDesc) {
		this.hsnGrpDesc = hsnGrpDesc;
	}

}
