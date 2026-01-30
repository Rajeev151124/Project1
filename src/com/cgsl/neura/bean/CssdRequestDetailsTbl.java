package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * CssdRequestDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CssdRequestDetailsTbl extends ActionForm {

	// Fields
	private Long requestId;
	private MasterSetTbl masterSetTbl;
	private MasterNursingStationTbl masterNursingStationTbl;
	private MasterSterilizationTbl masterSterilizationTbl;
	private Long issuedQty;
	private String comments;
	private String typeOfSterilization;
	private String requestBy;
	private String status;
	private Date dateOfRequest;
	private Date itemIssueDate;
	private String batchNo;
	private Long requestQty;
	private String setName;
	private String issuedBy;
	private String issueComments;
	private String recievedComments;
	private String recievedBy;
	private String rejectFlag;
	private Date rejectedDate;
	private Date recievedDate;
	private String note;
	private Byte isExpired;
	private Date generatedDate;
	private String generatedBy;
	private Long usedQty;
	private Long nonUsedQty;
	private String checkFlag;
	private String recallComments;
	private String resetComments;
	private String returnComments;
	private Set decontaminationZoneTbls = new HashSet(0);
	private Set processingAutoclaveTbls = new HashSet(0);
	private Set inspectionAssemblyZoneTbls = new HashSet(0);
	private Set cssdMiscellaneousTbls = new HashSet(0);
	private Set etoProcessingZoneTbls = new HashSet(0);

	

	// Property accessors

	public Long getRequestId() {
		return this.requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public MasterSetTbl getMasterSetTbl() {
		return this.masterSetTbl;
	}

	public void setMasterSetTbl(MasterSetTbl masterSetTbl) {
		this.masterSetTbl = masterSetTbl;
	}

	

	public MasterNursingStationTbl getMasterNursingStationTbl() {
		return this.masterNursingStationTbl;
	}

	public void setMasterNursingStationTbl(
			MasterNursingStationTbl masterNursingStationTbl) {
		this.masterNursingStationTbl = masterNursingStationTbl;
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

	public String getRequestBy() {
		return this.requestBy;
	}

	public void setRequestBy(String requestBy) {
		this.requestBy = requestBy;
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

	public String getIssuedBy() {
		return this.issuedBy;
	}

	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	}

	public String getIssueComments() {
		return this.issueComments;
	}

	public void setIssueComments(String issueComments) {
		this.issueComments = issueComments;
	}

	public String getRecievedComments() {
		return this.recievedComments;
	}

	public void setRecievedComments(String recievedComments) {
		this.recievedComments = recievedComments;
	}

	public String getRecievedBy() {
		return this.recievedBy;
	}

	public void setRecievedBy(String recievedBy) {
		this.recievedBy = recievedBy;
	}

	public String getRejectFlag() {
		return this.rejectFlag;
	}

	public void setRejectFlag(String rejectFlag) {
		this.rejectFlag = rejectFlag;
	}

	public Date getRejectedDate() {
		return this.rejectedDate;
	}

	public void setRejectedDate(Date rejectedDate) {
		this.rejectedDate = rejectedDate;
	}

	public Date getRecievedDate() {
		return this.recievedDate;
	}

	public void setRecievedDate(Date recievedDate) {
		this.recievedDate = recievedDate;
	}

	public String getNote() {
		return this.note;
	}

	public void setNote(String note) {
		this.note = note;
	}
	
	public Byte getIsExpired() {
		return isExpired;
	}

	public void setIsExpired(Byte isExpired) {
		this.isExpired = isExpired;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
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
	
	public Long getUsedQty() {
		return usedQty;
	}

	public void setUsedQty(Long usedQty) {
		this.usedQty = usedQty;
	}

	public Long getNonUsedQty() {
		return nonUsedQty;
	}
	
	public void setNonUsedQty(Long nonUsedQty) {
		this.nonUsedQty = nonUsedQty;
	}
	public String getCheckFlag() {
		return checkFlag;
	}

	public void setCheckFlag(String checkFlag) {
		this.checkFlag = checkFlag;
	}

	public String getRecallComments() {
		return recallComments;
	}

	public void setRecallComments(String recallComments) {
		this.recallComments = recallComments;
	}
	
	public String getResetComments() {
		return resetComments;
	}

	public void setResetComments(String resetComments) {
		this.resetComments = resetComments;
	}

	public String getReturnComments() {
		return returnComments;
	}

	public void setReturnComments(String returnComments) {
		this.returnComments = returnComments;
	}

	public Set getDecontaminationZoneTbls() {
		return this.decontaminationZoneTbls;
	}

	public void setDecontaminationZoneTbls(Set decontaminationZoneTbls) {
		this.decontaminationZoneTbls = decontaminationZoneTbls;
	}

	public Set getProcessingAutoclaveTbls() {
		return this.processingAutoclaveTbls;
	}

	public void setProcessingAutoclaveTbls(Set processingAutoclaveTbls) {
		this.processingAutoclaveTbls = processingAutoclaveTbls;
	}

	public Set getInspectionAssemblyZoneTbls() {
		return this.inspectionAssemblyZoneTbls;
	}

	public void setInspectionAssemblyZoneTbls(Set inspectionAssemblyZoneTbls) {
		this.inspectionAssemblyZoneTbls = inspectionAssemblyZoneTbls;
	}

	public Set getCssdMiscellaneousTbls() {
		return this.cssdMiscellaneousTbls;
	}

	public void setCssdMiscellaneousTbls(Set cssdMiscellaneousTbls) {
		this.cssdMiscellaneousTbls = cssdMiscellaneousTbls;
	}

	public Set getEtoProcessingZoneTbls() {
		return this.etoProcessingZoneTbls;
	}

	public void setEtoProcessingZoneTbls(Set etoProcessingZoneTbls) {
		this.etoProcessingZoneTbls = etoProcessingZoneTbls;
	}

}