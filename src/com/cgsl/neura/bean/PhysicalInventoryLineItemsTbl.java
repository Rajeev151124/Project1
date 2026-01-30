package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PhysicalInventoryLineItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PhysicalInventoryLineItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	

	private Integer physicalInventoryLineItemsId;
	private PhysicalInventoryHeaderTbl physicalInventoryHeaderTbl;
	private MasterStockTbl masterStockTbl;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String batch;
	private Double quantity;	
	private Double physicalQuantity;	  
	private Short aunFlag;
	private Short bdFlag;
	private String generatedBy;
	private Date generatedDate;

	// Constructors
	
	public Double getPhysicalQuantity() {
		return physicalQuantity;
	}

	public void setPhysicalQuantity(Double physicalQuantity) {
		this.physicalQuantity = physicalQuantity;
	}
	
	public Double getQuantity() {
		return quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}
	
	public String getGeneratedBy() {
		return generatedBy;
	}	

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedDate() {
		return generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public Integer getPhysicalInventoryLineItemsId() {
		return this.physicalInventoryLineItemsId;
	}

	public void setPhysicalInventoryLineItemsId(
			Integer physicalInventoryLineItemsId) {
		this.physicalInventoryLineItemsId = physicalInventoryLineItemsId;
	}

	public PhysicalInventoryHeaderTbl getPhysicalInventoryHeaderTbl() {
		return this.physicalInventoryHeaderTbl;
	}

	public void setPhysicalInventoryHeaderTbl(
			PhysicalInventoryHeaderTbl physicalInventoryHeaderTbl) {
		this.physicalInventoryHeaderTbl = physicalInventoryHeaderTbl;
	}

	public MasterStockTbl getMasterStockTbl() {
		return this.masterStockTbl;
	}

	public void setMasterStockTbl(MasterStockTbl masterStockTbl) {
		this.masterStockTbl = masterStockTbl;
	}

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

	public String getBatch() {
		return this.batch;
	}

	public void setBatch(String batch) {
		this.batch = batch;
	}

	public Short getAunFlag() {
		return this.aunFlag;
	}

	public void setAunFlag(Short aunFlag) {
		this.aunFlag = aunFlag;
	}

	public Short getBdFlag() {
		return this.bdFlag;
	}

	public void setBdFlag(Short bdFlag) {
		this.bdFlag = bdFlag;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

}