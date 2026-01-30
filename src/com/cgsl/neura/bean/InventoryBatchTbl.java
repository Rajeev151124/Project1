package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * InventoryBatchTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class InventoryBatchTbl extends ActionForm {

	// Fields

	private String materialDocumentId;
	/*private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterStoreTbl masterStoreTbl;
	private MasterLocationTbl masterLocationTbl;
	private MasterUomTbl masterUomTbl;
	private String batchNo;
	private Date productionDate;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private Integer quantity;
	private Date expDate;
	private Integer issueQuantity;
	private Double mrp;
	private Double vatPrice;
	private Byte isSale;
	private Date updatedDate;
	private String updatedBy;
	
	
	
	
	
	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	
	public Double getMrp() {
		return mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public Double getVatPrice() {
		return vatPrice;
	}

	public void setVatPrice(Double vatPrice) {
		this.vatPrice = vatPrice;
	}

	

	// Property accessors

	public String getMaterialDocumentId() {
		return materialDocumentId;
	}

	public void setMaterialDocumentId(String materialDocumentId) {
		this.materialDocumentId = materialDocumentId;
	}

	/*public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}
	
	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Date getProductionDate() {
		return this.productionDate;
	}

	public void setProductionDate(Date productionDate) {
		this.productionDate = productionDate;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Integer getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Date getExpDate() {
		return this.expDate;
	}

	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

	public Integer getIssueQuantity() {
		return this.issueQuantity;
	}

	public void setIssueQuantity(Integer issueQuantity) {
		this.issueQuantity = issueQuantity;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}
	
	public MasterUomTbl getMasterUomTbl() {
		return masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public Byte getIsSale() {
		return isSale;
	}

	public void setIsSale(Byte isSale) {
		this.isSale = isSale;
	}
	
	
}