package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterCostComponentStructureTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCostComponentStructureTbl extends ActionForm {

	// Fields

	private Integer costComponentStructureId;
	private String costComponentStructureCode;
	private String costComponentStructureDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	
	// Property accessors
	
	public Integer getCostComponentStructureId() {
		return costComponentStructureId;
	}
	public void setCostComponentStructureId(Integer costComponentStructureId) {
		this.costComponentStructureId = costComponentStructureId;
	}
	public String getCostComponentStructureCode() {
		return costComponentStructureCode;
	}
	public void setCostComponentStructureCode(String costComponentStructureCode) {
		this.costComponentStructureCode = costComponentStructureCode;
	}
	public String getCostComponentStructureDesc() {
		return costComponentStructureDesc;
	}
	public void setCostComponentStructureDesc(String costComponentStructureDesc) {
		this.costComponentStructureDesc = costComponentStructureDesc;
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