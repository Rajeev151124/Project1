package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.commons.fileupload.MultipartStream;
import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * EpisodeDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FileCreationTbl extends ActionForm implements java.io.Serializable {


	private Integer fileCreationId;
	private PatientDetailsTbl patientDetailsTbl;
	private String patientName;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private Date lastEpisodeDate;
	private String caseSheetId;
	private Integer locationId;
	private Byte status;
	private Byte fileStatus;
	private Date genDate;
	private Date genDateTime;
	private String genBy;
	private String updatedBy;
	private Date updatedDate;
	private Byte isExcel;
	private Byte isRequest;
	private Byte isTransfer;
	private String requestedBy; 
	private String requestedTo; 
	private Date raisedDate; 
	private Date raisedTime; 
	private Date transferDate; 
	private Date transferTime;
	private Byte isRejected;
	private Byte isConfirmReq;
	private String transferToLoc;
	private String transferBy;
	private String reqToLoc;
	private String raisedBy;
	private FormFile file;
	
	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}
	public Byte getIsConfirmReq() {
		return isConfirmReq;
	}
	public void setIsConfirmReq(Byte isConfirmReq) {
		this.isConfirmReq = isConfirmReq;
	}
	public String getTransferToLoc() {
		return transferToLoc;
	}
	public void setTransferToLoc(String transferToLoc) {
		this.transferToLoc = transferToLoc;
	}
	public String getTransferBy() {
		return transferBy;
	}
	public void setTransferBy(String transferBy) {
		this.transferBy = transferBy;
	}
	public String getReqToLoc() {
		return reqToLoc;
	}
	public void setReqToLoc(String reqToLoc) {
		this.reqToLoc = reqToLoc;
	}
	public String getRaisedBy() {
		return raisedBy;
	}
	public void setRaisedBy(String raisedBy) {
		this.raisedBy = raisedBy;
	}
	public Byte getIsExcel() {
		return isExcel;
	}
	public void setIsExcel(Byte isExcel) {
		this.isExcel = isExcel;
	}
	public Byte getIsRequest() {
		return isRequest;
	}
	public void setIsRequest(Byte isRequest) {
		this.isRequest = isRequest;
	}
	public Byte getIsTransfer() {
		return isTransfer;
	}
	public void setIsTransfer(Byte isTransfer) {
		this.isTransfer = isTransfer;
	}
	public String getRequestedBy() {
		return requestedBy;
	}
	public void setRequestedBy(String requestedBy) {
		this.requestedBy = requestedBy;
	}
	public String getRequestedTo() {
		return requestedTo;
	}
	public void setRequestedTo(String requestedTo) {
		this.requestedTo = requestedTo;
	}
	public Date getRaisedDate() {
		return raisedDate;
	}
	public void setRaisedDate(Date raisedDate) {
		this.raisedDate = raisedDate;
	}
	public Date getRaisedTime() {
		return raisedTime;
	}
	public void setRaisedTime(Date raisedTime) {
		this.raisedTime = raisedTime;
	}
	public Date getTransferDate() {
		return transferDate;
	}
	public void setTransferDate(Date transferDate) {
		this.transferDate = transferDate;
	}
	public Date getTransferTime() {
		return transferTime;
	}
	public void setTransferTime(Date transferTime) {
		this.transferTime = transferTime;
	}
	public Byte getIsRejected() {
		return isRejected;
	}
	public void setIsRejected(Byte isRejected) {
		this.isRejected = isRejected;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	public Integer getFileCreationId() {
		return fileCreationId;
	}
	public void setFileCreationId(Integer fileCreationId) {
		this.fileCreationId = fileCreationId;
	}
	
	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	/*public void setStatus(Byte status) {
		this.status = status;
	}*/
	public void setFileStatus(Byte fileStatus) {
		this.fileStatus = fileStatus;
	}
	public String getPatientName() {
		return patientName;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	
	public Date getLastEpisodeDate() {
		return lastEpisodeDate;
	}
	public void setLastEpisodeDate(Date lastEpisodeDate) {
		this.lastEpisodeDate = lastEpisodeDate;
	}
	public String getCaseSheetId() {
		return caseSheetId;
	}
	public void setCaseSheetId(String caseSheetId) {
		this.caseSheetId = caseSheetId;
	}
	
	
	public Integer getLocationId() {
		return locationId;
	}
	public void setLocationId(Integer locationId) {
		this.locationId = locationId;
	}
	public byte getStatus() {
		return status;
	}
	public void setStatus(byte status) {
		this.status = status;
	}
	public byte getFileStatus() {
		return fileStatus;
	}
	public void setFileStatus(byte fileStatus) {
		this.fileStatus = fileStatus;
	}
	public Date getGenDate() {
		return genDate;
	}
	public void setGenDate(Date genDate) {
		this.genDate = genDate;
	}
	public Date getGenDateTime() {
		return genDateTime;
	}
	public void setGenDateTime(Date genDateTime) {
		this.genDateTime = genDateTime;
	}
	public String getGenBy() {
		return genBy;
	}
	public void setGenBy(String genBy) {
		this.genBy = genBy;
	}
	
	
	
	
}
