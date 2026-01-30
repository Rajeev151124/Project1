package com.cgsl.neura.bean;
import java.util.Date;

import org.apache.struts.action.ActionForm;
public class ComplaintRecordingTbl extends ActionForm implements java.io.Serializable{
	private MasterComplaintTbl masterComplaintTbl;
	private Long complaintNo;
	private MasterDepartmentTbl fromDeptId;
	private MasterDepartmentTbl toDeptId;
	private String equipmentName;
	private String complaintReportedToTechnician;
	private String complaintDesc;
	private Date   complaintDateTime;
	private String complaintGivenBy;
	private String remarks;
	private String suggestionsOfVendor;
	private String status;
	private String statusRemarks;
	private String cancelledBy;
	private String cancelledRemarks;
	private Date   generatedDate;
	private Date   resolvedDateTime;
	private String tatDiff;
	private Date cancelledDate;
	private String updatedBy;
	private String inprocessBy;
	private String pendingBy;
	private String pendingWithVendorBy;
	private String closeBy;
	private Date updateDateTime;
	private Date complaintCancelDate;
	private String transferBy;
	private String transferRemarks;
	private Date transferDateTime;
	private String complaintType;
	private Date pendingDate;
	private Date pendingVendorDate;
	private String pendingFlag;
	private String pendingVendorFlag;
	
	public String getPendingFlag() {
		return pendingFlag;
	}
	public void setPendingFlag(String pendingFlag) {
		this.pendingFlag = pendingFlag;
	}
	public String getPendingVendorFlag() {
		return pendingVendorFlag;
	}
	public void setPendingVendorFlag(String pendingVendorFlag) {
		this.pendingVendorFlag = pendingVendorFlag;
	}
	public Date getPendingVendorDate() {
		return pendingVendorDate;
	}
	public void setPendingVendorDate(Date pendingVendorDate) {
		this.pendingVendorDate = pendingVendorDate;
	}
	public String getTransferBy() {
		return transferBy;
	}
	public void setTransferBy(String transferBy) {
		this.transferBy = transferBy;
	}
	public String getTransferRemarks() {
		return transferRemarks;
	}
	public void setTransferRemarks(String transferRemarks) {
		this.transferRemarks = transferRemarks;
	}
	public Date getTransferDateTime() {
		return transferDateTime;
	}
	public void setTransferDateTime(Date transferDateTime) {
		this.transferDateTime = transferDateTime;
	}
	public Date getComplaintCancelDate() {
		return complaintCancelDate;
	}
	public void setComplaintCancelDate(Date complaintCancelDate) {
		this.complaintCancelDate = complaintCancelDate;
	}
	public String getTatDiff() {
		return tatDiff;
	}
	public void setTatDiff(String tatDiff) {
		this.tatDiff = tatDiff;
	}
	public Date getResolvedDateTime() {
		return resolvedDateTime;
	}
	public void setResolvedDateTime(Date resolvedDateTime) {
		this.resolvedDateTime = resolvedDateTime;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getCancelledRemarks() {
		return cancelledRemarks;
	}
	public void setCancelledRemarks(String cancelledRemarks) {
		this.cancelledRemarks = cancelledRemarks;
	}
	public MasterComplaintTbl getMasterComplaintTbl() {
		return masterComplaintTbl;
	}
	public void setMasterComplaintTbl(MasterComplaintTbl masterComplaintTbl) {
		this.masterComplaintTbl = masterComplaintTbl;
	}
	
	public String getEquipmentName() {
		return equipmentName;
	}
	public void setEquipmentName(String equipmentName) {
		this.equipmentName = equipmentName;
	}
	public String getComplaintReportedToTechnician() {
		return complaintReportedToTechnician;
	}
	public void setComplaintReportedToTechnician(
			String complaintReportedToTechnician) {
		this.complaintReportedToTechnician = complaintReportedToTechnician;
	}
	public String getComplaintDesc() {
		return complaintDesc;
	}
	public void setComplaintDesc(String complaintDesc) {
		this.complaintDesc = complaintDesc;
	}
	public Date getComplaintDateTime() {
		return complaintDateTime;
	}
	public void setComplaintDateTime(Date complaintDateTime) {
		this.complaintDateTime = complaintDateTime;
	}
	public String getComplaintGivenBy() {
		return complaintGivenBy;
	}
	public void setComplaintGivenBy(String complaintGivenBy) {
		this.complaintGivenBy = complaintGivenBy;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getSuggestionsOfVendor() {
		return suggestionsOfVendor;
	}

	public void setSuggestionsOfVendor(String suggestionsOfVendor) {
		this.suggestionsOfVendor = suggestionsOfVendor;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getStatusRemarks() {
		return statusRemarks;
	}
	public void setStatusRemarks(String statusRemarks) {
		this.statusRemarks = statusRemarks;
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
	public Long getComplaintNo() {
		return complaintNo;
	}
	public void setComplaintNo(Long complaintNo) {
		this.complaintNo = complaintNo;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public MasterDepartmentTbl getFromDeptId() {
		return fromDeptId;
	}
	public void setFromDeptId(MasterDepartmentTbl fromDeptId) {
		this.fromDeptId = fromDeptId;
	}
	public MasterDepartmentTbl getToDeptId() {
		return toDeptId;
	}
	public void setToDeptId(MasterDepartmentTbl toDeptId) {
		this.toDeptId = toDeptId;
	}
	public String getInprocessBy() {
		return inprocessBy;
	}
	public void setInprocessBy(String inprocessBy) {
		this.inprocessBy = inprocessBy;
	}
	public String getPendingBy() {
		return pendingBy;
	}
	public void setPendingBy(String pendingBy) {
		this.pendingBy = pendingBy;
	}
	public String getPendingWithVendorBy() {
		return pendingWithVendorBy;
	}
	public void setPendingWithVendorBy(String pendingWithVendorBy) {
		this.pendingWithVendorBy = pendingWithVendorBy;
	}
	public String getCloseBy() {
		return closeBy;
	}
	public void setCloseBy(String closeBy) {
		this.closeBy = closeBy;
	}
	public Date getUpdateDateTime() {
		return updateDateTime;
	}
	public void setUpdateDateTime(Date updateDateTime) {
		this.updateDateTime = updateDateTime;
	}
	public String getComplaintType() {
		return complaintType;
	}
	public void setComplaintType(String complaintType) {
		this.complaintType = complaintType;
	}
	public Date getPendingDate() {
		return pendingDate;
	}
	public void setPendingDate(Date pendingDate) {
		this.pendingDate = pendingDate;
	}
	
	



}
