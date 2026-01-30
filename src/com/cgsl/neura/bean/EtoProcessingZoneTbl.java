package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
import java.util.Date;

/**
 * EtoProcessingZoneTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class EtoProcessingZoneTbl extends ActionForm {

	// Fields

	private Long etoId;
	private MasterSetTbl masterSetTbl;
	private MasterPackagingTbl masterPackagingTbl;
	private CssdSendSetDetailsTbl cssdSendSetDetailsTbl;
	private MasterIndicatorsTbl masterIndicatorsTbl;
	private CssdRequestDetailsTbl cssdRequestDetailsTbl;
	private Long qty;
	private String comments;
	private String sentBy;
	private String technician;
	private Date operatedTime;
	private String note;
	private Date expiryDate;
	private String batchNo;
	private String status;
	private String generatedBy;
	private Date generatedDate;
	private Byte isExpired;

	// Constructors

	
	// Property accessors

	public Long getEtoId() {
		return this.etoId;
	}

	public void setEtoId(Long etoId) {
		this.etoId = etoId;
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

	public CssdSendSetDetailsTbl getCssdSendSetDetailsTbl() {
		return this.cssdSendSetDetailsTbl;
	}

	public void setCssdSendSetDetailsTbl(
			CssdSendSetDetailsTbl cssdSendSetDetailsTbl) {
		this.cssdSendSetDetailsTbl = cssdSendSetDetailsTbl;
	}

	public MasterIndicatorsTbl getMasterIndicatorsTbl() {
		return this.masterIndicatorsTbl;
	}

	public void setMasterIndicatorsTbl(MasterIndicatorsTbl masterIndicatorsTbl) {
		this.masterIndicatorsTbl = masterIndicatorsTbl;
	}

	public CssdRequestDetailsTbl getCssdRequestDetailsTbl() {
		return this.cssdRequestDetailsTbl;
	}

	public void setCssdRequestDetailsTbl(
			CssdRequestDetailsTbl cssdRequestDetailsTbl) {
		this.cssdRequestDetailsTbl = cssdRequestDetailsTbl;
	}

	public Long getQty() {
		return this.qty;
	}

	public void setQty(Long qty) {
		this.qty = qty;
	}

	public String getComments() {
		return this.comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getSentBy() {
		return this.sentBy;
	}

	public void setSentBy(String sentBy) {
		this.sentBy = sentBy;
	}

	public String getTechnician() {
		return this.technician;
	}

	public void setTechnician(String technician) {
		this.technician = technician;
	}

	public Date getOperatedTime() {
		return this.operatedTime;
	}

	public void setOperatedTime(Date operatedTime) {
		this.operatedTime = operatedTime;
	}

	public String getNote() {
		return this.note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public Byte getIsExpired() {
		return isExpired;
	}

	public void setIsExpired(Byte isExpired) {
		this.isExpired = isExpired;
	}
	
}