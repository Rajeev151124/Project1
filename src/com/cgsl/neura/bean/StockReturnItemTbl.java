package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * StockReturnItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class StockReturnItemTbl  extends ActionForm {

	// Fields

	private Long returnItemId;
	private StockReturnHeaderTbl stockReturnHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String description;
	private String uom;
	private Long quantityOnHand;
	private Long returnQuantity;
	private String remarks;
	private String deleteFlag;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String status;
	private Date expiryDate;
	private String batchNo;
	private String plant;
	private String store;
	private Double mrp;
	private Long recievedQty;
	private String cancelReason;
	private Date cancelledDate;
	private String cancelledBy;
	private Long indentReturnClearenceNo;
	private String acceptFlag;
	private String approveFlag;

	
	// Property accessors

	public Long getReturnItemId() {
		return this.returnItemId;
	}

	public void setReturnItemId(Long returnItemId) {
		this.returnItemId = returnItemId;
	}

	public StockReturnHeaderTbl getStockReturnHeaderTbl() {
		return this.stockReturnHeaderTbl;
	}

	public void setStockReturnHeaderTbl(
			StockReturnHeaderTbl stockReturnHeaderTbl) {
		this.stockReturnHeaderTbl = stockReturnHeaderTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUom() {
		return this.uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public Long getQuantityOnHand() {
		return this.quantityOnHand;
	}

	public void setQuantityOnHand(Long quantityOnHand) {
		this.quantityOnHand = quantityOnHand;
	}

	public Long getReturnQuantity() {
		return this.returnQuantity;
	}

	public void setReturnQuantity(Long returnQuantity) {
		this.returnQuantity = returnQuantity;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDeleteFlag() {
		return this.deleteFlag;
	}

	public void setDeleteFlag(String deleteFlag) {
		this.deleteFlag = deleteFlag;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getPlant() {
		return this.plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public String getStore() {
		return this.store;
	}

	public void setStore(String store) {
		this.store = store;
	}

	public Double getMrp() {
		return this.mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public Long getRecievedQty() {
		return this.recievedQty;
	}

	public void setRecievedQty(Long recievedQty) {
		this.recievedQty = recievedQty;
	}

	public String getCancelReason() {
		return this.cancelReason;
	}

	public void setCancelReason(String cancelReason) {
		this.cancelReason = cancelReason;
	}

	public Date getCancelledDate() {
		return this.cancelledDate;
	}

	public void setCancelledDate(Date cancelledDate) {
		this.cancelledDate = cancelledDate;
	}

	public String getCancelledBy() {
		return this.cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public Long getIndentReturnClearenceNo() {
		return indentReturnClearenceNo;
	}

	public void setIndentReturnClearenceNo(Long indentReturnClearenceNo) {
		this.indentReturnClearenceNo = indentReturnClearenceNo;
	}

	public String getAcceptFlag() {
		return acceptFlag;
	}

	public void setAcceptFlag(String acceptFlag) {
		this.acceptFlag = acceptFlag;
	}

	public String getApproveFlag() {
		return approveFlag;
	}

	public void setApproveFlag(String approveFlag) {
		this.approveFlag = approveFlag;
	}
	
	
	
}