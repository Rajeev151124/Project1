package com.cgsl.neura.bean;

import java.util.Date;

/**
 * MaterialTransferIssueItemTbl entity. @author MyEclipse Persistence Tools
 */

public class MaterialTransferIssueItemTbl {

	// Fields

	private Long transferIssueItemId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MaterialTransferItemTbl materialTransferItemTbl;
	private MaterialTransferIssueHeaderTbl materialTransferIssueHeaderTbl;
	private MasterUomTbl masterUomTbl;
	private String materialDesc;
	private Long qtyOnHand;
	private Long issuedQty;
	private Long approvedQty;
	private String remarks;
	private String approvedBy;
	private String issuedBy;
	private String batchNo;
	private Date mfgDate;
	private Date expiryDate;
	private Double mrp;
	private String plant;
	private String indentClearenceNo;
	private String aknowledgeFlag;//it means Approve
	private String issueFlag;
	//Added following columns when user clicks disapprove
	private Byte disApproveFlag;
	private String disApproveBy;
	private Date disApproveDate;
	private String disApproveReason;
	private Date issueDate;
	private Date approveDate;

	
	// Property accessors

	public Long getTransferIssueItemId() {
		return this.transferIssueItemId;
	}

	public void setTransferIssueItemId(Long transferIssueItemId) {
		this.transferIssueItemId = transferIssueItemId;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public MaterialTransferItemTbl getMaterialTransferItemTbl() {
		return this.materialTransferItemTbl;
	}

	public void setMaterialTransferItemTbl(
			MaterialTransferItemTbl materialTransferItemTbl) {
		this.materialTransferItemTbl = materialTransferItemTbl;
	}

	public MaterialTransferIssueHeaderTbl getMaterialTransferIssueHeaderTbl() {
		return this.materialTransferIssueHeaderTbl;
	}

	public void setMaterialTransferIssueHeaderTbl(
			MaterialTransferIssueHeaderTbl materialTransferIssueHeaderTbl) {
		this.materialTransferIssueHeaderTbl = materialTransferIssueHeaderTbl;
	}

	public MasterUomTbl getMasterUomTbl() {
		return this.masterUomTbl;
	}

	public void setMasterUomTbl(MasterUomTbl masterUomTbl) {
		this.masterUomTbl = masterUomTbl;
	}

	public String getMaterialDesc() {
		return this.materialDesc;
	}

	public void setMaterialDesc(String materialDesc) {
		this.materialDesc = materialDesc;
	}

	public Long getQtyOnHand() {
		return this.qtyOnHand;
	}

	public void setQtyOnHand(Long qtyOnHand) {
		this.qtyOnHand = qtyOnHand;
	}

	public Long getIssuedQty() {
		return this.issuedQty;
	}

	public void setIssuedQty(Long issuedQty) {
		this.issuedQty = issuedQty;
	}

	public Long getApprovedQty() {
		return this.approvedQty;
	}

	public void setApprovedQty(Long approvedQty) {
		this.approvedQty = approvedQty;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getApprovedBy() {
		return this.approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getIssuedBy() {
		return this.issuedBy;
	}

	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Date getMfgDate() {
		return this.mfgDate;
	}

	public void setMfgDate(Date mfgDate) {
		this.mfgDate = mfgDate;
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

	public String getPlant() {
		return this.plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public String getIndentClearenceNo() {
		return this.indentClearenceNo;
	}

	public void setIndentClearenceNo(String indentClearenceNo) {
		this.indentClearenceNo = indentClearenceNo;
	}

	public String getAknowledgeFlag() {
		return this.aknowledgeFlag;
	}

	public void setAknowledgeFlag(String aknowledgeFlag) {
		this.aknowledgeFlag = aknowledgeFlag;
	}

	public String getIssueFlag() {
		return this.issueFlag;
	}

	public void setIssueFlag(String issueFlag) {
		this.issueFlag = issueFlag;
	}

	public Byte getDisApproveFlag() {
		return disApproveFlag;
	}

	public void setDisApproveFlag(Byte disApproveFlag) {
		this.disApproveFlag = disApproveFlag;
	}

	public String getDisApproveBy() {
		return disApproveBy;
	}

	public void setDisApproveBy(String disApproveBy) {
		this.disApproveBy = disApproveBy;
	}

	public Date getDisApproveDate() {
		return disApproveDate;
	}

	public void setDisApproveDate(Date disApproveDate) {
		this.disApproveDate = disApproveDate;
	}

	public String getDisApproveReason() {
		return disApproveReason;
	}

	public void setDisApproveReason(String disApproveReason) {
		this.disApproveReason = disApproveReason;
	}

	public Date getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(Date issueDate) {
		this.issueDate = issueDate;
	}

	public Date getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}
	
	

}