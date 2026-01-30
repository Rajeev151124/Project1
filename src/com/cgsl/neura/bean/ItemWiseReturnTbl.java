package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * GoodsReceiveItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ItemWiseReturnTbl extends ActionForm  {

	// Fields
	private String returnItemId;
	private MasterStoreTbl masterStoreTbl;
	private ItemWiseReturnHeaderTbl itemWiseReturnHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;

	private Integer lineNo;
	private Double acctualQty;
	private Double returnedQty;
	private Double returnedAmt;
	private Double purchaseRate;
	private Double mrp;
	private Date expiryDate;
	private String invoiceNo;
	private String batchNo;
	private Double vatPerc;
	private Double vatAmount;
	
	
	private Date generatedTime;
	private String generatedBy;
	private Date generatedDate;
	
	private MasterGstTaxTbl cgstTaxId;
	private MasterGstTaxTbl sgstTaxId;
	private MasterGstTaxTbl igstTaxId;
	private Double cgstItemAmt;
	private Double sgstItemAmt;
	private Double igstItemAmt;
	
	public String getReturnItemId() {
		return returnItemId;
	}
	public void setReturnItemId(String returnItemId) {
		this.returnItemId = returnItemId;
	}
	public MasterStoreTbl getMasterStoreTbl() {
		return masterStoreTbl;
	}
	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}
	
	public ItemWiseReturnHeaderTbl getItemWiseReturnHeaderTbl() {
		return itemWiseReturnHeaderTbl;
	}
	public void setItemWiseReturnHeaderTbl(
			ItemWiseReturnHeaderTbl itemWiseReturnHeaderTbl) {
		this.itemWiseReturnHeaderTbl = itemWiseReturnHeaderTbl;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public Integer getLineNo() {
		return lineNo;
	}
	public void setLineNo(Integer lineNo) {
		this.lineNo = lineNo;
	}
	public Double getAcctualQty() {
		return acctualQty;
	}
	public void setAcctualQty(Double acctualQty) {
		this.acctualQty = acctualQty;
	}
	public Double getReturnedQty() {
		return returnedQty;
	}
	public void setReturnedQty(Double returnedQty) {
		this.returnedQty = returnedQty;
	}
	public Double getReturnedAmt() {
		return returnedAmt;
	}
	public void setReturnedAmt(Double returnedAmt) {
		this.returnedAmt = returnedAmt;
	}
	public Double getPurchaseRate() {
		return purchaseRate;
	}
	public void setPurchaseRate(Double purchaseRate) {
		this.purchaseRate = purchaseRate;
	}
	public Double getMrp() {
		return mrp;
	}
	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Double getVatPerc() {
		return vatPerc;
	}
	public void setVatPerc(Double vatPerc) {
		this.vatPerc = vatPerc;
	}
	public Double getVatAmount() {
		return vatAmount;
	}
	public void setVatAmount(Double vatAmount) {
		this.vatAmount = vatAmount;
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
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public MasterGstTaxTbl getCgstTaxId() {
		return cgstTaxId;
	}
	public MasterGstTaxTbl getSgstTaxId() {
		return sgstTaxId;
	}
	public MasterGstTaxTbl getIgstTaxId() {
		return igstTaxId;
	}
	public Double getCgstItemAmt() {
		return cgstItemAmt;
	}
	public Double getSgstItemAmt() {
		return sgstItemAmt;
	}
	public Double getIgstItemAmt() {
		return igstItemAmt;
	}
	public void setCgstTaxId(MasterGstTaxTbl cgstTaxId) {
		this.cgstTaxId = cgstTaxId;
	}
	public void setSgstTaxId(MasterGstTaxTbl sgstTaxId) {
		this.sgstTaxId = sgstTaxId;
	}
	public void setIgstTaxId(MasterGstTaxTbl igstTaxId) {
		this.igstTaxId = igstTaxId;
	}
	public void setCgstItemAmt(Double cgstItemAmt) {
		this.cgstItemAmt = cgstItemAmt;
	}
	public void setSgstItemAmt(Double sgstItemAmt) {
		this.sgstItemAmt = sgstItemAmt;
	}
	public void setIgstItemAmt(Double igstItemAmt) {
		this.igstItemAmt = igstItemAmt;
	}
	
	

}