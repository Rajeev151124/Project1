package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * IndentHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IndentHeaderTbl extends ActionForm{
	// Fields
	private Long indentHeaderId;
	//private MasterToStoreTbl masterToStoreTbl;
	//private MasterFromStoreTbl masterFromStoreTbl;
	private MasterStoreTbl masterStoreTblforfromstore;
	private MasterStoreTbl masterStoreTblfortostore;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private String approvedBy;
	private Date generatedTime;
	private String generatedBy;
	private Date generatedDate;
	private String cancelledFlag;
	private String cancelledBy;
	private String cancelledRemark;
	private String status;
	private String rejectedReasons;
	private String loginBy;
	private String remarks;
	private String subStoreStatus;
	private Set indentItemTbls = new HashSet(0);
	private Set indentIssueHeaderTbls = new HashSet(0);

	// Property accessors
	public Long getIndentHeaderId() {
		return this.indentHeaderId;
	}

	public void setIndentHeaderId(Long indentHeaderId) {
		this.indentHeaderId = indentHeaderId;
	}
	
	public MasterStoreTbl getMasterStoreTblforfromstore() {
		return masterStoreTblforfromstore;
	}

	public void setMasterStoreTblforfromstore(
			MasterStoreTbl masterStoreTblforfromstore) {
		this.masterStoreTblforfromstore = masterStoreTblforfromstore;
	}

	public MasterStoreTbl getMasterStoreTblfortostore() {
		return masterStoreTblfortostore;
	}

	public void setMasterStoreTblfortostore(MasterStoreTbl masterStoreTblfortostore) {
		this.masterStoreTblfortostore = masterStoreTblfortostore;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return this.msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public String getApprovedBy() {
		return this.approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Date getGeneratedDate() {
		return generatedDate;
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

	public String getCancelledFlag() {
		return this.cancelledFlag;
	}

	public void setCancelledFlag(String cancelledFlag) {
		this.cancelledFlag = cancelledFlag;
	}

	public String getCancelledBy() {
		return this.cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public String getCancelledRemark() {
		return this.cancelledRemark;
	}

	public void setCancelledRemark(String cancelledRemark) {
		this.cancelledRemark = cancelledRemark;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRejectedReasons() {
		return this.rejectedReasons;
	}

	public void setRejectedReasons(String rejectedReasons) {
		this.rejectedReasons = rejectedReasons;
	}

	public String getLoginBy() {
		return this.loginBy;
	}

	public void setLoginBy(String loginBy) {
		this.loginBy = loginBy;
	}

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	public String getSubStoreStatus() {
		return subStoreStatus;
	}

	public void setSubStoreStatus(String subStoreStatus) {
		this.subStoreStatus = subStoreStatus;
	}

	public Set getIndentItemTbls() {
		return this.indentItemTbls;
	}

	public void setIndentItemTbls(Set indentItemTbls) {
		this.indentItemTbls = indentItemTbls;
	}

	public Set getIndentIssueHeaderTbls() {
		return this.indentIssueHeaderTbls;
	}

	public void setIndentIssueHeaderTbls(Set indentIssueHeaderTbls) {
		this.indentIssueHeaderTbls = indentIssueHeaderTbls;
	}

}