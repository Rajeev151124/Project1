package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class FileTrackingTbl extends ActionForm implements java.io.Serializable {

	private Integer fileTrackingId;
	private PatientDetailsTbl patientDetailsTbl;
	private MasterFileLocationTbl masterFileLocationTblFromLocation;
	private MasterFileLocationTbl masterFileLocationTblToLocation;
	private MasterDepartmentTbl masterDepartmentTbl;
	private EmpDetailsTbl empDetailsTbl;
	private String status;
	private String reason;
	private String fromGeneratedBy;
	private String toGeneratedBy;
	private Date fromGeneratedDate;
	private Date toGeneratedDate;
	private Date fromGeneratedTime;
	private Date toGeneratedTime;
	private String cancelledBy;
	private String cancelledRemarks;
	private Date cancelledTime;
	private Date cancelledDate;
	private String acceptedBy;
	private Date acceptedDate;
	private Date acceptedTime;
	
	public Integer getFileTrackingId() {
		return fileTrackingId;
	}
	public void setFileTrackingId(Integer fileTrackingId) {
		this.fileTrackingId = fileTrackingId;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public MasterFileLocationTbl getMasterFileLocationTblFromLocation() {
		return masterFileLocationTblFromLocation;
	}
	public void setMasterFileLocationTblFromLocation(
			MasterFileLocationTbl masterFileLocationTblFromLocation) {
		this.masterFileLocationTblFromLocation = masterFileLocationTblFromLocation;
	}
	public MasterFileLocationTbl getMasterFileLocationTblToLocation() {
		return masterFileLocationTblToLocation;
	}
	public void setMasterFileLocationTblToLocation(
			MasterFileLocationTbl masterFileLocationTblToLocation) {
		this.masterFileLocationTblToLocation = masterFileLocationTblToLocation;
	}
	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return masterDepartmentTbl;
	}
	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getFromGeneratedBy() {
		return fromGeneratedBy;
	}
	public void setFromGeneratedBy(String fromGeneratedBy) {
		this.fromGeneratedBy = fromGeneratedBy;
	}
	public String getToGeneratedBy() {
		return toGeneratedBy;
	}
	public void setToGeneratedBy(String toGeneratedBy) {
		this.toGeneratedBy = toGeneratedBy;
	}
	public Date getFromGeneratedDate() {
		return fromGeneratedDate;
	}
	public void setFromGeneratedDate(Date fromGeneratedDate) {
		this.fromGeneratedDate = fromGeneratedDate;
	}
	public Date getToGeneratedDate() {
		return toGeneratedDate;
	}
	public void setToGeneratedDate(Date toGeneratedDate) {
		this.toGeneratedDate = toGeneratedDate;
	}
	public Date getFromGeneratedTime() {
		return fromGeneratedTime;
	}
	public void setFromGeneratedTime(Date fromGeneratedTime) {
		this.fromGeneratedTime = fromGeneratedTime;
	}
	public Date getToGeneratedTime() {
		return toGeneratedTime;
	}
	public void setToGeneratedTime(Date toGeneratedTime) {
		this.toGeneratedTime = toGeneratedTime;
	}
	public String getCancelledBy() {
		return cancelledBy;
	}
	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}
	public String getCancelledRemarks() {
		return cancelledRemarks;
	}
	public void setCancelledRemarks(String cancelledRemarks) {
		this.cancelledRemarks = cancelledRemarks;
	}
	public Date getCancelledTime() {
		return cancelledTime;
	}
	public void setCancelledTime(Date cancelledTime) {
		this.cancelledTime = cancelledTime;
	}
	public Date getCancelledDate() {
		return cancelledDate;
	}
	public void setCancelledDate(Date cancelledDate) {
		this.cancelledDate = cancelledDate;
	}
	public String getAcceptedBy() {
		return acceptedBy;
	}
	public void setAcceptedBy(String acceptedBy) {
		this.acceptedBy = acceptedBy;
	}
	public Date getAcceptedDate() {
		return acceptedDate;
	}
	public void setAcceptedDate(Date acceptedDate) {
		this.acceptedDate = acceptedDate;
	}
	public Date getAcceptedTime() {
		return acceptedTime;
	}
	public void setAcceptedTime(Date acceptedTime) {
		this.acceptedTime = acceptedTime;
	}
	
}
