package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * CssdSendSetDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CssdSendSetDetailsTbl extends ActionForm {

	// Fields

	private Long sendSetId;
	private MasterSetTbl masterSetTbl;
	private MasterPackagingTbl masterPackagingTbl;
	private MasterNursingStationTbl masterNursingStationTbl;
	private MasterWardTbl masterWardTbl;
	private MasterSterilizationTbl masterSterilizationTbl;
	private Long issuedQty;
	private String comments;
	private String typeOfSterilization;
	private String sentBy;
	private String note;
	private String status;
	private Date dateOfRequest;
	private Date itemIssueDate;
	private String batchNo;
	private Long requestQty;
	private String setName;
	private String wardCode;
	private String rejectedBy;
	private String rejectedReason;
	private Date rejectedDate;
	private String rejectedFlag;
	private String captureFrom;
	private Date expiryDate;
	private Byte isExpired;
	private String generatedBy;
	private Date generatedDate;
	private Set cssdMiscellaneousTbls = new HashSet(0);
	private Set decontaminationZoneTbls = new HashSet(0);
	private Set etoProcessingZoneTbls = new HashSet(0);
	private Set inspectionAssemblyZoneTbls = new HashSet(0);
	private Set processingAutoclaveTbls = new HashSet(0);

	// Constructors

	
	// Property accessors

	public Long getSendSetId() {
		return this.sendSetId;
	}

	public void setSendSetId(Long sendSetId) {
		this.sendSetId = sendSetId;
	}

	public MasterSetTbl getMasterSetTbl() {
		return this.masterSetTbl;
	}

	public void setMasterSetTbl(MasterSetTbl masterSetTbl) {
		this.masterSetTbl = masterSetTbl;
	}

	public MasterPackagingTbl getMasterPackagingTbl() {
		return this.masterPackagingTbl;
	}

	public void setMasterPackagingTbl(MasterPackagingTbl masterPackagingTbl) {
		this.masterPackagingTbl = masterPackagingTbl;
	}

	

	public MasterNursingStationTbl getMasterNursingStationTbl() {
		return masterNursingStationTbl;
	}

	public void setMasterNursingStationTbl(
			MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
	}

	public MasterWardTbl getMasterWardTbl() {
		return this.masterWardTbl;
	}

	public void setMasterWardTbl(MasterWardTbl masterWardTbl) {
		this.masterWardTbl = masterWardTbl;
	}

	public MasterSterilizationTbl getMasterSterilizationTbl() {
		return this.masterSterilizationTbl;
	}

	public void setMasterSterilizationTbl(
			MasterSterilizationTbl masterSterilizationTbl) {
		this.masterSterilizationTbl = masterSterilizationTbl;
	}

	public Long getIssuedQty() {
		return this.issuedQty;
	}

	public void setIssuedQty(Long issuedQty) {
		this.issuedQty = issuedQty;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getTypeOfSterilization() {
		return this.typeOfSterilization;
	}

	public void setTypeOfSterilization(String typeOfSterilization) {
		this.typeOfSterilization = typeOfSterilization;
	}

	public String getSentBy() {
		return this.sentBy;
	}

	public void setSentBy(String sentBy) {
		this.sentBy = sentBy;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getDateOfRequest() {
		return this.dateOfRequest;
	}

	public void setDateOfRequest(Date dateOfRequest) {
		this.dateOfRequest = dateOfRequest;
	}

	public Date getItemIssueDate() {
		return this.itemIssueDate;
	}

	public void setItemIssueDate(Date itemIssueDate) {
		this.itemIssueDate = itemIssueDate;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Long getRequestQty() {
		return this.requestQty;
	}

	public void setRequestQty(Long requestQty) {
		this.requestQty = requestQty;
	}

	public String getSetName() {
		return this.setName;
	}

	public void setSetName(String setName) {
		this.setName = setName;
	}

	public String getWardCode() {
		return this.wardCode;
	}

	public void setWardCode(String wardCode) {
		this.wardCode = wardCode;
	}

	public String getRejectedBy() {
		return this.rejectedBy;
	}

	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}

	public String getRejectedReason() {
		return this.rejectedReason;
	}

	public void setRejectedReason(String rejectedReason) {
		this.rejectedReason = rejectedReason;
	}

	public Date getRejectedDate() {
		return this.rejectedDate;
	}

	public void setRejectedDate(Date rejectedDate) {
		this.rejectedDate = rejectedDate;
	}

	public String getRejectedFlag() {
		return this.rejectedFlag;
	}

	public void setRejectedFlag(String rejectedFlag) {
		this.rejectedFlag = rejectedFlag;
	}

	public String getCaptureFrom() {
		return this.captureFrom;
	}

	public void setCaptureFrom(String captureFrom) {
		this.captureFrom = captureFrom;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}
	

	public Byte getIsExpired() {
		return isExpired;
	}

	public void setIsExpired(Byte isExpired) {
		this.isExpired = isExpired;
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

	public Set getCssdMiscellaneousTbls() {
		return this.cssdMiscellaneousTbls;
	}

	public void setCssdMiscellaneousTbls(Set cssdMiscellaneousTbls) {
		this.cssdMiscellaneousTbls = cssdMiscellaneousTbls;
	}

	public Set getDecontaminationZoneTbls() {
		return this.decontaminationZoneTbls;
	}

	public void setDecontaminationZoneTbls(Set decontaminationZoneTbls) {
		this.decontaminationZoneTbls = decontaminationZoneTbls;
	}

	public Set getEtoProcessingZoneTbls() {
		return this.etoProcessingZoneTbls;
	}

	public void setEtoProcessingZoneTbls(Set etoProcessingZoneTbls) {
		this.etoProcessingZoneTbls = etoProcessingZoneTbls;
	}

	public Set getInspectionAssemblyZoneTbls() {
		return this.inspectionAssemblyZoneTbls;
	}

	public void setInspectionAssemblyZoneTbls(Set inspectionAssemblyZoneTbls) {
		this.inspectionAssemblyZoneTbls = inspectionAssemblyZoneTbls;
	}

	public Set getProcessingAutoclaveTbls() {
		return this.processingAutoclaveTbls;
	}

	public void setProcessingAutoclaveTbls(Set processingAutoclaveTbls) {
		this.processingAutoclaveTbls = processingAutoclaveTbls;
	}

}