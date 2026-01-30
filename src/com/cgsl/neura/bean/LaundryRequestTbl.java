package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * LaundryRequestTbl entity. @author MyEclipse Persistence Tools
 */

public class LaundryRequestTbl extends ActionForm {

	// Fields

	private Long laundryRequestId;
	private MasterFloorTbl masterFloorTbl;
	private MasterLaundryItemTbl masterLaundryItemTbl;
	private MasterStoreTbl masterStoreTblByForToStoreId;
	//private LaundryInventoryTbl laundryInventoryTbl;
	private MasterStoreTbl masterStoreTblByStoreId;
	private Long quantity;
	private String generatedBy;
	private Date generatedDate;
	
	private String requestBy;
	private String status;
	private String comments;
	
	private Date itemIssueDate;
	private String issuedBy;
	private Long issuedItem;
	private String issueComments;
	private String notes;
	
	private String cancelledBy;
	private Date cancelledDate;
	private String cancelledReason;
	private String subStoreStatus;
	private String approvedBy;
	
	private Set LaundryRequestItemTbl = new HashSet(0);

	

	// Constructors

	/** default constructor */
	public LaundryRequestTbl() {
	}

	/** full constructor */
	public LaundryRequestTbl(MasterFromStoreTbl masterFromStoreTbl,
			MasterBedTbl masterBedTbl,
			MasterLaundryItemTbl masterLaundryItemTbl, Long quantity,
			String generatedBy, Date generatedDate) {
		
		//this.masterLaundryItemTbl = masterLaundryItemTbl;
		this.quantity = quantity;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Long getLaundryRequestId() {
		return this.laundryRequestId;
	}

	public void setLaundryRequestId(Long laundryRequestId) {
		this.laundryRequestId = laundryRequestId;
	}

	public MasterFloorTbl getMasterFloorTbl() {
		return masterFloorTbl;
	}

	public void setMasterFloorTbl(MasterFloorTbl masterFloorTbl) {
		this.masterFloorTbl = masterFloorTbl;
	}

	public MasterLaundryItemTbl getMasterLaundryItemTbl() {
		return this.masterLaundryItemTbl;
	}

	public void setMasterLaundryItemTbl(
			MasterLaundryItemTbl masterLaundryItemTbl) {
		this.masterLaundryItemTbl = masterLaundryItemTbl;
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

	public Long getQuantity() {
		return this.quantity;
	}

	/*public LaundryInventoryTbl getLaundryInventoryTbl() {
		return laundryInventoryTbl;
	}

	public void setLaundryInventoryTbl(LaundryInventoryTbl laundryInventoryTbl) {
		this.laundryInventoryTbl = laundryInventoryTbl;
	}*/

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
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

	public String getRequestBy() {
		return requestBy;
	}

	public void setRequestBy(String requestBy) {
		this.requestBy = requestBy;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getItemIssueDate() {
		return itemIssueDate;
	}

	public void setItemIssueDate(Date itemIssueDate) {
		this.itemIssueDate = itemIssueDate;
	}

	public String getIssuedBy() {
		return issuedBy;
	}

	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	}

	public Long getIssuedItem() {
		return issuedItem;
	}

	public void setIssuedItem(Long issuedItem) {
		this.issuedItem = issuedItem;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public String getIssueComments() {
		return issueComments;
	}

	public void setIssueComments(String issueComments) {
		this.issueComments = issueComments;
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

	public String getCancelledReason() {
		return cancelledReason;
	}

	public void setCancelledReason(String cancelledReason) {
		this.cancelledReason = cancelledReason;
	}

	public Set getLaundryRequestItemTbl() {
		return LaundryRequestItemTbl;
	}

	public void setLaundryRequestItemTbl(Set laundryRequestItemTbl) {
		LaundryRequestItemTbl = laundryRequestItemTbl;
	}
	
	
	
	
	
	
	

}