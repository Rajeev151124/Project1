package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MaterialTransferReturnItemTbl entity. @author MyEclipse Persistence Tools
 */

public class MaterialTransferReturnItemTbl extends ActionForm{
	// Fields
	private Long transferReturnItemId;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MaterialTransferIssueItemTbl materialTransferIssueItemTbl;
	private MaterialTransferReturnHeaderTbl materialTransferReturnHeaderTbl;
	private Long qtyOnHand;
	private Long returnRequestQty;
	private Long returnApprovalQty;
	//private String batchNo;
	//private Date expiryDate;
	private Byte isApproved;
	private String approvedBy;
	private Date approvedDate;
	private String approvedRemarks;
	private Byte isDisApproved;
	private String disApprovedBy;
	private Date disApprovedDate;
	private String disApprovedRemarks;
	
	// Property accessors
	
	public Long getTransferReturnItemId() {
		return transferReturnItemId;
	}
	public void setTransferReturnItemId(Long transferReturnItemId) {
		this.transferReturnItemId = transferReturnItemId;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}
	public MaterialTransferIssueItemTbl getMaterialTransferIssueItemTbl() {
		return materialTransferIssueItemTbl;
	}
	public void setMaterialTransferIssueItemTbl(
			MaterialTransferIssueItemTbl materialTransferIssueItemTbl) {
		this.materialTransferIssueItemTbl = materialTransferIssueItemTbl;
	}
	public MaterialTransferReturnHeaderTbl getMaterialTransferReturnHeaderTbl() {
		return materialTransferReturnHeaderTbl;
	}
	public void setMaterialTransferReturnHeaderTbl(
			MaterialTransferReturnHeaderTbl materialTransferReturnHeaderTbl) {
		this.materialTransferReturnHeaderTbl = materialTransferReturnHeaderTbl;
	}
	public Long getQtyOnHand() {
		return qtyOnHand;
	}
	public void setQtyOnHand(Long qtyOnHand) {
		this.qtyOnHand = qtyOnHand;
	}
	public Long getReturnRequestQty() {
		return returnRequestQty;
	}
	public void setReturnRequestQty(Long returnRequestQty) {
		this.returnRequestQty = returnRequestQty;
	}
	public Long getReturnApprovalQty() {
		return returnApprovalQty;
	}
	public void setReturnApprovalQty(Long returnApprovalQty) {
		this.returnApprovalQty = returnApprovalQty;
	}
	/*public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public Date getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}*/
	public Byte getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(Byte isApproved) {
		this.isApproved = isApproved;
	}
	public String getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Date getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(Date approvedDate) {
		this.approvedDate = approvedDate;
	}
	
	public Byte getIsDisApproved() {
		return isDisApproved;
	}
	public void setIsDisApproved(Byte isDisApproved) {
		this.isDisApproved = isDisApproved;
	}
	public String getDisApprovedBy() {
		return disApprovedBy;
	}
	public void setDisApprovedBy(String disApprovedBy) {
		this.disApprovedBy = disApprovedBy;
	}
	public Date getDisApprovedDate() {
		return disApprovedDate;
	}
	public void setDisApprovedDate(Date disApprovedDate) {
		this.disApprovedDate = disApprovedDate;
	}
	public String getApprovedRemarks() {
		return approvedRemarks;
	}
	public void setApprovedRemarks(String approvedRemarks) {
		this.approvedRemarks = approvedRemarks;
	}
	public String getDisApprovedRemarks() {
		return disApprovedRemarks;
	}
	public void setDisApprovedRemarks(String disApprovedRemarks) {
		this.disApprovedRemarks = disApprovedRemarks;
	}
	

	
	
	
	
	

}