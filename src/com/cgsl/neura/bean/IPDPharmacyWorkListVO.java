package com.cgsl.neura.bean;

import java.util.Date;

/**
 * @author ram.srinivas
 *
 */
public class IPDPharmacyWorkListVO {
	private String patientId="";
	private String episodeId="";
	private String firstName="";
	private String lastName;
	private String dob="";
	private String bedName="";
	private String bedId="";
	private String nursinStationName="";
	private String roomName="";
	private String floor="";
	private String priorityZone="";
	private String generatedBy="";
	private Date generatedDate;
	private Date generatedTime;
	private Integer quantityChanged; 
	private String reasonForChange;
	private Integer serviceRenderedId; 
	private String patientCategory="";
	private String indentedBy="";
	private Integer quantity;
	private String orderId;
	private String pharmacyIssueStatus;
	private String stockIssueId;
	private Integer lineItemNo;
	private Integer returnQty;
	private String dosage;
	private String patientCategoryId="";
	
	public String getDosage() {
		return dosage;
	}
	public void setDosage(String dosage) {
		this.dosage = dosage;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getEpisodeId() {
		return episodeId;
	}
	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getBedName() {
		return bedName;
	}
	public void setBedName(String bedName) {
		this.bedName = bedName;
	}
	public String getNursinStationName() {
		return nursinStationName;
	}
	public void setNursinStationName(String nursinStationName) {
		this.nursinStationName = nursinStationName;
	}
	public String getRoomName() {
		return roomName;
	}
	public void setRoomName(String roomName) {
		this.roomName = roomName;
	}
	public String getPriorityZone() {
		return priorityZone;
	}
	public void setPriorityZone(String priorityZone) {
		this.priorityZone = priorityZone;
	}
	public String getBedId() {
		return bedId;
	}
	public void setBedId(String bedId) {
		this.bedId = bedId;
	}	
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public String getFloor() {
		return floor;
	}
	public void setFloor(String floor) {
		this.floor = floor;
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
	public Integer getQuantityChanged() {
		return quantityChanged;
	}
	public void setQuantityChanged(Integer quantityChanged) {
		this.quantityChanged = quantityChanged;
	}
	public String getReasonForChange() {
		return reasonForChange;
	}
	public void setReasonForChange(String reasonForChange) {
		this.reasonForChange = reasonForChange;
	}
	public Integer getServiceRenderedId() {
		return serviceRenderedId;
	}
	public void setServiceRenderedId(Integer serviceRenderedId) {
		this.serviceRenderedId = serviceRenderedId;
	}
	public String getPatientCategory() {
		return patientCategory;
	}
	public void setPatientCategory(String patientCategory) {
		this.patientCategory = patientCategory;
	}
	public String getIndentedBy() {
		return indentedBy;
	}
	public void setIndentedBy(String indentedBy) {
		this.indentedBy = indentedBy;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	
	public String getPharmacyIssueStatus() {
		return pharmacyIssueStatus;
	}

	public void setPharmacyIssueStatus(String pharmacyIssueStatus) {
		this.pharmacyIssueStatus = pharmacyIssueStatus;
	}
	public String getStockIssueId() {
		return stockIssueId;
	}
	public void setStockIssueId(String stockIssueId) {
		this.stockIssueId = stockIssueId;
	}
	public Integer getLineItemNo() {
		return lineItemNo;
	}
	public void setLineItemNo(Integer lineItemNo) {
		this.lineItemNo = lineItemNo;
	}
	public Integer getReturnQty() {
		return returnQty;
	}
	public void setReturnQty(Integer returnQty) {
		this.returnQty = returnQty;
	}
	public String getPatientCategoryId() {
		return patientCategoryId;
	}
	public void setPatientCategoryId(String patientCategoryId) {
		this.patientCategoryId = patientCategoryId;
	}
	
}
