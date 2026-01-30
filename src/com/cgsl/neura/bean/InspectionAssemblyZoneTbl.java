package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
import java.util.Date;

/**
 * InspectionAssemblyZoneTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class InspectionAssemblyZoneTbl extends ActionForm {

	// Fields

	private Long inspId;
	private MasterSetTbl masterSetTbl;
	private MasterPackagingTbl masterPackagingTbl;
	private CssdSendSetDetailsTbl cssdSendSetDetailsTbl;
	private MasterIndicatorsTbl masterIndicatorsTbl;
	private CssdRequestDetailsTbl cssdRequestDetailsTbl;
	private Long qty;
	private String comments;
	private String sentBy;
	private String performBy;
	private Date operatedDate;
	private String note;
	private Date expiryDate;
	private String batchNo;
	private String status;
	private String generatedBy;
	private Date generatedDate;
	private Byte isExpired;


	// Property accessors

	public Long getInspId() {
		return this.inspId;
	}

	public void setInspId(Long inspId) {
		this.inspId = inspId;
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

	public String getPerformBy() {
		return this.performBy;
	}

	public void setPerformBy(String performBy) {
		this.performBy = performBy;
	}

	public Date getOperatedDate() {
		return this.operatedDate;
	}

	public void setOperatedDate(Date operatedDate) {
		this.operatedDate = operatedDate;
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