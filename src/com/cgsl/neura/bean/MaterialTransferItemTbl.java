package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MaterialTransferItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MaterialTransferItemTbl extends ActionForm {

	// Fields

	private Long transferItemId;
	private MaterialTransferHeaderTbl materialTransferHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String description;
	private String uom;
	private Long qtyOnHand;
	private Long qty;
	private String remarks;
	private String status;
	private String approvedBy;
	private String batchNo;
	private Date mfgDate;
	private Date expiryDate;
	private Double mrp;
	private Date cancelledDate;
	private String cancelledReason;
	private String cancelledBy;
	private String deleteFlag;
	private String plant;
	private String store;
	private String indentClearenceNo;
	private Long issueQty;
	private String approveFlag;
	private String acceptFlag;
	private String disapprovalStatus;
	
	
	// Property accessors

	public Long getTransferItemId() {
		return this.transferItemId;
	}

	public void setTransferItemId(Long transferItemId) {
		this.transferItemId = transferItemId;
	}

	public MaterialTransferHeaderTbl getMaterialTransferHeaderTbl() {
		return this.materialTransferHeaderTbl;
	}

	public void setMaterialTransferHeaderTbl(
			MaterialTransferHeaderTbl materialTransferHeaderTbl) {
		this.materialTransferHeaderTbl = materialTransferHeaderTbl;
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

	public Long getQtyOnHand() {
		return this.qtyOnHand;
	}

	public void setQtyOnHand(Long qtyOnHand) {
		this.qtyOnHand = qtyOnHand;
	}

	public Long getQty() {
		return this.qty;
	}

	public void setQty(Long qty) {
		this.qty = qty;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getApprovedBy() {
		return this.approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Double getMrp() {
		return this.mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public Date getCancelledDate() {
		return this.cancelledDate;
	}

	public void setCancelledDate(Date cancelledDate) {
		this.cancelledDate = cancelledDate;
	}

	public String getCancelledReason() {
		return this.cancelledReason;
	}

	public void setCancelledReason(String cancelledReason) {
		this.cancelledReason = cancelledReason;
	}

	public String getCancelledBy() {
		return this.cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public String getDeleteFlag() {
		return this.deleteFlag;
	}

	public void setDeleteFlag(String deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	public String getPlant() {
		return plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public String getStore() {
		return store;
	}

	public void setStore(String store) {
		this.store = store;
	}

	public String getIndentClearenceNo() {
		return indentClearenceNo;
	}

	public void setIndentClearenceNo(String indentClearenceNo) {
		this.indentClearenceNo = indentClearenceNo;
	}

	public Long getIssueQty() {
		return issueQty;
	}

	public void setIssueQty(Long issueQty) {
		this.issueQty = issueQty;
	}

	public String getApproveFlag() {
		return approveFlag;
	}

	public void setApproveFlag(String approveFlag) {
		this.approveFlag = approveFlag;
	}

	public String getAcceptFlag() {
		return acceptFlag;
	}

	public void setAcceptFlag(String acceptFlag) {
		this.acceptFlag = acceptFlag;
	}

	public Date getMfgDate() {
		return mfgDate;
	}

	public void setMfgDate(Date mfgDate) {
		this.mfgDate = mfgDate;
	}
	public String getDisapprovalStatus() {
		return disapprovalStatus;
	}

	public void setDisapprovalStatus(String disapprovalStatus) {
		this.disapprovalStatus = disapprovalStatus;
	}
}