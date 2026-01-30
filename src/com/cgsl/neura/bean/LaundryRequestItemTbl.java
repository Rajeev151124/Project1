package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * LaundryRequestItemTbl entity. @author MyEclipse Persistence Tools
 */

public class LaundryRequestItemTbl extends ActionForm {

	// Fields 

	private Long laundryRequestItemId;
	private LaundryRequestTbl laundryRequestTbl;
	private MasterStoreTbl masterStoreTblByForToStoreId;
	private MasterLaundryItemTbl masterLaundryItemTbl;
	private LaundryInventoryTbl laundryInventoryTbl;
	private MasterLaundrySetTbl masterLaundrySetTbl;
	private MasterStoreTbl masterStoreTblByStoreId;
	private Long requestedQuantity;
	private Long stockQuantity;
	
	private Date itemIssueDate;
	private Long issuedQuantity;
	private String issueComments;
	
	private String status;
	private Integer discardQuantity;
	private String discardComments;
	private Date dicardDate;
	
	private Long reqddiscardQuantity;
	private String issueStatus;
	
	
	

	private Date generatedDate;
	private String generatedBy;
	private String subStoreStatus;
	private String approvedBy;

	// Constructors

	/** default constructor */
	public LaundryRequestItemTbl() {
	}

	/** minimal constructor */
	public LaundryRequestItemTbl(Long laundryRequestItemId) {
		this.laundryRequestItemId = laundryRequestItemId;
	}

	/** full constructor */
	public LaundryRequestItemTbl(Long laundryRequestItemId,
			LaundryRequestTbl laundryRequestTbl,
			MasterLaundryItemTbl masterLaundryItemTbl,
			MasterLaundrySetTbl masterLaundrySetTbl, Long requestedQuantity,
			Long stockQuantity, Date generatedDate, String generatedBy) {
		this.laundryRequestItemId = laundryRequestItemId;
		this.laundryRequestTbl = laundryRequestTbl;
		//this.masterLaundryItemTbl = masterLaundryItemTbl;
		this.masterLaundrySetTbl = masterLaundrySetTbl;
		this.requestedQuantity = requestedQuantity;
		this.stockQuantity = stockQuantity;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
	}

	// Property accessors

	public Long getLaundryRequestItemId() {
		return this.laundryRequestItemId;
	}

	public void setLaundryRequestItemId(Long laundryRequestItemId) {
		this.laundryRequestItemId = laundryRequestItemId;
	}

	public LaundryRequestTbl getLaundryRequestTbl() {
		return this.laundryRequestTbl;
	}
    
	

	public Long getReqddiscardQuantity() {
		return reqddiscardQuantity;
	}

	public void setReqddiscardQuantity(Long reqddiscardQuantity) {
		this.reqddiscardQuantity = reqddiscardQuantity;
	}

	public void setLaundryRequestTbl(LaundryRequestTbl laundryRequestTbl) {
		this.laundryRequestTbl = laundryRequestTbl;
	}

	public MasterLaundryItemTbl getMasterLaundryItemTbl() {
		return this.masterLaundryItemTbl;
	}

	public void setMasterLaundryItemTbl(
			MasterLaundryItemTbl masterLaundryItemTbl) {
		this.masterLaundryItemTbl = masterLaundryItemTbl;
	}
    
	public MasterLaundrySetTbl getMasterLaundrySetTbl() {
		return this.masterLaundrySetTbl;
	}

	public LaundryInventoryTbl getLaundryInventoryTbl() {
		return laundryInventoryTbl;
	}

	public void setLaundryInventoryTbl(LaundryInventoryTbl laundryInventoryTbl) {
		this.laundryInventoryTbl = laundryInventoryTbl;
	}

	public void setMasterLaundrySetTbl(MasterLaundrySetTbl masterLaundrySetTbl) {
		this.masterLaundrySetTbl = masterLaundrySetTbl;
	}

	public Long getRequestedQuantity() {
		return this.requestedQuantity;
	}

	public void setRequestedQuantity(Long requestedQuantity) {
		this.requestedQuantity = requestedQuantity;
	}

	public Long getStockQuantity() {
		return this.stockQuantity;
	}

	public void setStockQuantity(Long stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public MasterStoreTbl getMasterStoreTblByForToStoreId() {
		return masterStoreTblByForToStoreId;
	}

	public void setMasterStoreTblByForToStoreId(
			MasterStoreTbl masterStoreTblByForToStoreId) {
		this.masterStoreTblByForToStoreId = masterStoreTblByForToStoreId;
	}

	public MasterStoreTbl getMasterStoreTblByStoreId() {
		return masterStoreTblByStoreId;
	}

	public void setMasterStoreTblByStoreId(MasterStoreTbl masterStoreTblByStoreId) {
		this.masterStoreTblByStoreId = masterStoreTblByStoreId;
	}

	public String getSubStoreStatus() {
		return subStoreStatus;
	}

	public void setSubStoreStatus(String subStoreStatus) {
		this.subStoreStatus = subStoreStatus;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getItemIssueDate() {
		return itemIssueDate;
	}

	public void setItemIssueDate(Date itemIssueDate) {
		this.itemIssueDate = itemIssueDate;
	}

	public Long getIssuedQuantity() {
		return issuedQuantity;
	}

	public void setIssuedQuantity(Long issuedQuantity) {
		this.issuedQuantity = issuedQuantity;
	}

	public String getIssueComments() {
		return issueComments;
	}

	public void setIssueComments(String issueComments) {
		this.issueComments = issueComments;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getDiscardQuantity() {
		return discardQuantity;
	}

	public void setDiscardQuantity(Integer discardQuantity) {
		this.discardQuantity = discardQuantity;
	}

	public String getDiscardComments() {
		return discardComments;
	}

	public void setDiscardComments(String discardComments) {
		this.discardComments = discardComments;
	}

	public Date getDicardDate() {
		return dicardDate;
	}

	public void setDicardDate(Date dicardDate) {
		this.dicardDate = dicardDate;
	}

		
	public String getIssueStatus() {
		return issueStatus;
	}

	public void setIssueStatus(String issueStatus) {
		this.issueStatus = issueStatus;
	}
	

}