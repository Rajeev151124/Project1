package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * IndentItemTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IndentItemTbl extends ActionForm {

	// Fields

	private Long indentItemId;
	private IndentHeaderTbl indentHeaderTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String description;
	private String uom;
	private Long quantityOnHand;
	private Long requiredQuantity;
	private String remarks;
	private String deleteFlag;
	private Date generatedDate;
	private Date generatedTime;
	private String generatedBy;
	private String cancelledReason;
	private String cancelledBy;
	private Date cancelledDate;
	private Long issueQty;
	private String plant;
	private String store;
	private String batchNum;
	private String indentClearenceNo;
	private Date mfgDate;
	private Date expiryDate;
	private String indentSubStrClearenceNo;
	private Long pendingQty;
	private String approveFlag;
	private Long totalapproveQty;

	

	// Property accessors

	public Long getIndentItemId() {
		return this.indentItemId;
	}

	public void setIndentItemId(Long indentItemId) {
		this.indentItemId = indentItemId;
	}

	public IndentHeaderTbl getIndentHeaderTbl() {
		return this.indentHeaderTbl;
	}

	public void setIndentHeaderTbl(IndentHeaderTbl indentHeaderTbl) {
		this.indentHeaderTbl = indentHeaderTbl;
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

	public Long getRequiredQuantity() {
		return this.requiredQuantity;
	}

	public void setRequiredQuantity(Long requiredQuantity) {
		this.requiredQuantity = requiredQuantity;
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

	public String getCancelledReason() {
		return cancelledReason;
	}

	public void setCancelledReason(String cancelledReason) {
		this.cancelledReason = cancelledReason;
	}

	public String getCancelledBy() {
		return cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public Date getCancelledDate() {
		return cancelledDate;
	}

	public void setCancelledDate(Date cancelledDate) {
		this.cancelledDate = cancelledDate;
	}

	public Long getIssueQty() {
		return issueQty;
	}

	public void setIssueQty(Long issueQty) {
		this.issueQty = issueQty;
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

	public String getBatchNum() {
		return batchNum;
	}

	public void setBatchNum(String batchNum) {
		this.batchNum = batchNum;
	}

	public String getIndentClearenceNo() {
		return indentClearenceNo;
	}

	public void setIndentClearenceNo(String indentClearenceNo) {
		this.indentClearenceNo = indentClearenceNo;
	}

	public Date getMfgDate() {
		return mfgDate;
	}

	public void setMfgDate(Date mfgDate) {
		this.mfgDate = mfgDate;
	}

	public String getIndentSubStrClearenceNo() {
		return indentSubStrClearenceNo;
	}

	public void setIndentSubStrClearenceNo(String indentSubStrClearenceNo) {
		this.indentSubStrClearenceNo = indentSubStrClearenceNo;
	}

	public Long getPendingQty() {
		return pendingQty;
	}

	public void setPendingQty(Long pendingQty) {
		this.pendingQty = pendingQty;
	}

	public String getApproveFlag() {
		return approveFlag;
	}

	public void setApproveFlag(String approveFlag) {
		this.approveFlag = approveFlag;
	}

	public Long getTotalapproveQty() {
		return totalapproveQty;
	}

	public void setTotalapproveQty(Long totalapproveQty) {
		this.totalapproveQty = totalapproveQty;
	}

	public Date getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	
	
}