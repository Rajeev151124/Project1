package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;
/**
 * VendorAdvanceLineItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VendorAdvanceLineItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer vendorAdvanceLineItemsId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterAccountTypeTbl masterAccountTypeTbl;
	private VendorAdvanceHeaderTbl vendorAdvanceHeaderTbl;
	/*private MasterServiceEntityTbl masterServiceEntityTbl;*/
	//private MasterGlAccountTbl masterGlAccountTbl;
	private MasterVendorTbl masterVendorTbl;
	private String postingKey;
	private Double amount;
	private String generatedBy;
	private Date generatedDate;
	//private String specialGlAccountIndicator;


	// Property accessors
	
	public MasterVendorTbl getMasterVendorTbl() {
		return masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
	}

	public Integer getVendorAdvanceLineItemsId() {
		return this.vendorAdvanceLineItemsId;
	}

	public void setVendorAdvanceLineItemsId(Integer vendorAdvanceLineItemsId) {
		this.vendorAdvanceLineItemsId = vendorAdvanceLineItemsId;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterAccountTypeTbl getMasterAccountTypeTbl() {
		return this.masterAccountTypeTbl;
	}

	public void setMasterAccountTypeTbl(
			MasterAccountTypeTbl masterAccountTypeTbl) {
		this.masterAccountTypeTbl = masterAccountTypeTbl;
	}

	public VendorAdvanceHeaderTbl getVendorAdvanceHeaderTbl() {
		return this.vendorAdvanceHeaderTbl;
	}

	public void setVendorAdvanceHeaderTbl(
			VendorAdvanceHeaderTbl vendorAdvanceHeaderTbl) {
		this.vendorAdvanceHeaderTbl = vendorAdvanceHeaderTbl;
	}

	/*public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}*/

	public String getPostingKey() {
		return this.postingKey;
	}

	public void setPostingKey(String postingKey) {
		this.postingKey = postingKey;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	/*public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}*/

}