package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CssdMiscellaneousTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CssdMiscellaneousTbl extends ActionForm {

	// Fields

	private Long miscId;
	private MasterSetTbl masterSetTbl;
	private MasterPackagingTbl masterPackagingTbl;
	private CssdSendSetDetailsTbl cssdSendSetDetailsTbl;
	private CssdRequestDetailsTbl cssdRequestDetailsTbl;
	private MasterSterilizationTbl masterSterilizationTbl;
	private Long qty;
	private String comments;
	private String loginBy;
	private Date operatedDate;
	private Date expiryDate;
	private Long batchNum;
	private String status;

	

	// Property accessors

	public Long getMiscId() {
		return this.miscId;
	}

	public void setMiscId(Long miscId) {
		this.miscId = miscId;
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

	public CssdRequestDetailsTbl getCssdRequestDetailsTbl() {
		return this.cssdRequestDetailsTbl;
	}

	public void setCssdRequestDetailsTbl(
			CssdRequestDetailsTbl cssdRequestDetailsTbl) {
		this.cssdRequestDetailsTbl = cssdRequestDetailsTbl;
	}
	public MasterSterilizationTbl getMasterSterilizationTbl() {
		return this.masterSterilizationTbl;
	}

	public void setMasterSterilizationTbl(
			MasterSterilizationTbl masterSterilizationTbl) {
		this.masterSterilizationTbl = masterSterilizationTbl;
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

	public String getLoginBy() {
		return this.loginBy;
	}

	public void setLoginBy(String loginBy) {
		this.loginBy = loginBy;
	}

	public Date getOperatedDate() {
		return this.operatedDate;
	}

	public void setOperatedDate(Date operatedDate) {
		this.operatedDate = operatedDate;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
	}

	public Long getBatchNum() {
		return this.batchNum;
	}

	public void setBatchNum(Long batchNum) {
		this.batchNum = batchNum;
	}
	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}