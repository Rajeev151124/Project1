package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterPatientcategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPricingMatrixHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields  
    private Integer pricingMatrixHeaderId;
	private MasterPatientcategoryTbl masterPatientcategoryTbl ;
	private MasterRateTypeTbl masterRateTypeTbl ;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDate;
	
	// Property accessors
	
	
	public String getGeneratedBy() {
		return generatedBy;
	}
	public Integer getPricingMatrixHeaderId() {
		return pricingMatrixHeaderId;
	}
	public void setPricingMatrixHeaderId(Integer pricingMatrixHeaderId) {
		this.pricingMatrixHeaderId = pricingMatrixHeaderId;
	}
	public MasterPatientcategoryTbl getMasterPatientcategoryTbl() {
		return masterPatientcategoryTbl;
	}
	public void setMasterPatientcategoryTbl(
			MasterPatientcategoryTbl masterPatientcategoryTbl) {
		this.masterPatientcategoryTbl = masterPatientcategoryTbl;
	}
	public MasterRateTypeTbl getMasterRateTypeTbl() {
		return masterRateTypeTbl;
	}
	public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
		this.masterRateTypeTbl = masterRateTypeTbl;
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