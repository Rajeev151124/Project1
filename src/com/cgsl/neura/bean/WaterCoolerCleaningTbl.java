package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;



@SuppressWarnings("serial")
public class WaterCoolerCleaningTbl extends ActionForm implements java.io.Serializable {

	
	private Integer waterCoolerId;
	private Date cleanedDate;
	private String cleanedBy;
	private Date nextDue;
	private String remarks;
	private String nsgOfficerSign;
	private String cmoSign;
	private String generatedBy;
	private Date generatedDate; 
	private Integer locationId;
	
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	private Date generatedTime;
	public Integer getWaterCoolerId() {
		return waterCoolerId;
	}
	public void setWaterCoolerId(Integer waterCoolerId) {
		this.waterCoolerId = waterCoolerId;
	}
	public Date getCleanedDate() {
		return cleanedDate;
	}
	public void setCleanedDate(Date cleanedDate) {
		this.cleanedDate = cleanedDate;
	}
	public String getCleanedBy() {
		return cleanedBy;
	}
	public void setCleanedBy(String cleanedBy) {
		this.cleanedBy = cleanedBy;
	}
	public Date getNextDue() {
		return nextDue;
	}
	public void setNextDue(Date nextDue) {
		this.nextDue = nextDue;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getNsgOfficerSign() {
		return nsgOfficerSign;
	}
	public void setNsgOfficerSign(String nsgOfficerSign) {
		this.nsgOfficerSign = nsgOfficerSign;
	}
	public String getCmoSign() {
		return cmoSign;
	}
	public void setCmoSign(String cmoSign) {
		this.cmoSign = cmoSign;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public Byte getDeleteFlag() {
		return deleteFlag;
	}
	public void setDeleteFlag(Byte deleteFlag) {
		this.deleteFlag = deleteFlag;
	}
	private String updatedBy;
	private Date updatedDate;
	private Byte deleteFlag;
	
}