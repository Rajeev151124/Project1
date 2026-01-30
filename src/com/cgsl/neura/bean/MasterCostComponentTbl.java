package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterCostComponentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCostComponentTbl extends ActionForm {

	// Fields

	private Integer costComponentId;
	private MasterCostComponentStructureTbl masterCostComponentStructureTbl;
	private String costComponentCode;
	private String costComponentDesc;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date updatedDateTime;
	
	// Property accessors
	
	public Integer getCostComponentId() {
		return costComponentId;
	}
	public void setCostComponentId(Integer costComponentId) {
		this.costComponentId = costComponentId;
	}
	public MasterCostComponentStructureTbl getMasterCostComponentStructureTbl() {
		return masterCostComponentStructureTbl;
	}
	public void setMasterCostComponentStructureTbl(
			MasterCostComponentStructureTbl masterCostComponentStructureTbl) {
		this.masterCostComponentStructureTbl = masterCostComponentStructureTbl;
	}
	public String getCostComponentCode() {
		return costComponentCode;
	}
	public void setCostComponentCode(String costComponentCode) {
		this.costComponentCode = costComponentCode;
	}
	public String getCostComponentDesc() {
		return costComponentDesc;
	}
	public void setCostComponentDesc(String costComponentDesc) {
		this.costComponentDesc = costComponentDesc;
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