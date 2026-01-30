package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MasterPatientcategoryTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPricingMatrixItemTbl extends ActionForm implements java.io.Serializable {

	// Fields  
    private Integer pricingMatrixItemId;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterPricingMatrixHeaderTbl masterPricingMatrixHeaderTbl;
	private String billingType;
	private String generatedBy;
	private String updatedBy;
	private Date generatedDate;
	private Date updatedDate;
	
	// Property accessors
	
	
	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}
	public Integer getPricingMatrixItemId() {
		return pricingMatrixItemId;
	}
	public void setPricingMatrixItemId(Integer pricingMatrixItemId) {
		this.pricingMatrixItemId = pricingMatrixItemId;
	}
	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	public String getBillingType() {
		return billingType;
	}
	public void setBillingType(String billingType) {
		this.billingType = billingType;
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
	public MasterPricingMatrixHeaderTbl getMasterPricingMatrixHeaderTbl() {
		return masterPricingMatrixHeaderTbl;
	}
	public void setMasterPricingMatrixHeaderTbl(
			MasterPricingMatrixHeaderTbl masterPricingMatrixHeaderTbl) {
		this.masterPricingMatrixHeaderTbl = masterPricingMatrixHeaderTbl;
	}

	
}