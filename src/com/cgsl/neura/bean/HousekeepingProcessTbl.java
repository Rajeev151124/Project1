package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * HousekeepingProcessTbl entity. @author MyEclipse Persistence Tools
 */

public class HousekeepingProcessTbl extends ActionForm {

	// Fields

	private String maintainceProcessId;
	private MasterBedTbl masterBedTbl;
	private MasterHousekeepingMaintanceItemTbl masterHousekeepingMaintanceItemTbl;
	private Long quantity;
	private String status;
	private String remarks;
	private String generatedBy;
	private Date generatedDate;
	private Short checkFlag;
	public Short confirmFlag;
	private String checkStatus;
	
	//ManitenaceConfirm
	private String maintenanceDoneRemarks;
	private Double amount;
	private Date maintenanceDoneDate;
	private Integer noOfPersons;
	
	//HousekeepingHOD Confirm;
	private Date authorizationDate;
	
	

	// Constructors

	/** default constructor */
	public HousekeepingProcessTbl() {
	}

	/** full constructor */
	public HousekeepingProcessTbl(
			MasterBedTbl masterBedTbl,
			MasterHousekeepingMaintanceItemTbl masterHousekeepingMaintanceItemTbl,
			Long quantity, String status, String remarks, String ceneratedBy,
			Date generatedDate, Short checkFlag) {
		this.masterBedTbl = masterBedTbl;
		this.masterHousekeepingMaintanceItemTbl = masterHousekeepingMaintanceItemTbl;
		this.quantity = quantity;
		this.status = status;
		this.remarks = remarks;
		this.generatedBy = ceneratedBy;
		this.generatedDate = generatedDate;
		this.checkFlag = checkFlag;
	}

	// Property accessors

	public String getMaintainceProcessId() {
		return this.maintainceProcessId;
	}

	public void setMaintainceProcessId(String maintainceProcessId) {
		this.maintainceProcessId = maintainceProcessId;
	}

	public MasterBedTbl getMasterBedTbl() {
		return this.masterBedTbl;
	}

	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}

	public MasterHousekeepingMaintanceItemTbl getMasterHousekeepingMaintanceItemTbl() {
		return this.masterHousekeepingMaintanceItemTbl;
	}

	public void setMasterHousekeepingMaintanceItemTbl(
			MasterHousekeepingMaintanceItemTbl masterHousekeepingMaintanceItemTbl) {
		this.masterHousekeepingMaintanceItemTbl = masterHousekeepingMaintanceItemTbl;
	}

	public Long getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	
	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public Short getCheckFlag() {
		return this.checkFlag;
	}

	public void setCheckFlag(Short checkFlag) {
		this.checkFlag = checkFlag;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Short getConfirmFlag() {
		return confirmFlag;
	}

	public void setConfirmFlag(Short confirmFlag) {
		this.confirmFlag = confirmFlag;
	}

	
	public String getMaintenanceDoneRemarks() {
		return maintenanceDoneRemarks;
	}

	public void setMaintenanceDoneRemarks(String maintenanceDoneRemarks) {
		this.maintenanceDoneRemarks = maintenanceDoneRemarks;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	

	public Date getMaintenanceDoneDate() {
		return maintenanceDoneDate;
	}

	public void setMaintenanceDoneDate(Date maintenanceDoneDate) {
		this.maintenanceDoneDate = maintenanceDoneDate;
	}

	

	public Integer getNoOfPersons() {
		return noOfPersons;
	}

	public void setNoOfPersons(Integer noOfPersons) {
		this.noOfPersons = noOfPersons;
	}

	public Date getAuthorizationDate() {
		return authorizationDate;
	}

	public void setAuthorizationDate(Date authorizationDate) {
		this.authorizationDate = authorizationDate;
	}

	public String getCheckStatus() {
		return checkStatus;
	}

	public void setCheckStatus(String checkStatus) {
		this.checkStatus = checkStatus;
	}
	
	
	
	
	
	
	

}