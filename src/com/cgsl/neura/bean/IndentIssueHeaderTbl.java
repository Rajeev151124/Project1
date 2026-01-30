package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * IndentIssueHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class IndentIssueHeaderTbl extends ActionForm {

	// Fields

	private Long indentIssueHeaderId;
	private IndentHeaderTbl indentHeaderTbl;
	private IndentItemTbl indentItemTbl;
	private MasterStoreTbl masterStoreTblforfromstore;
	private MasterStoreTbl masterStoreTblfortostore;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String status;
	private String returnBy;
	private Date returnDate;
	private Date returnTime;
	private String returnReason;
	private String approvedBy;
	private String loginBy;
	private String remarks;
	private String rejectedReasons;
	private Set indentIssueItemTbls = new HashSet(0);

	
	
	// Property accessors

	public Long getIndentIssueHeaderId() {
		return this.indentIssueHeaderId;
	}

	public void setIndentIssueHeaderId(Long indentIssueHeaderId) {
		this.indentIssueHeaderId = indentIssueHeaderId;
	}

	public IndentHeaderTbl getIndentHeaderTbl() {
		return this.indentHeaderTbl;
	}

	public void setIndentHeaderTbl(IndentHeaderTbl indentHeaderTbl) {
		this.indentHeaderTbl = indentHeaderTbl;
	}
	
	public IndentItemTbl getIndentItemTbl() {
		return indentItemTbl;
	}

	public void setIndentItemTbl(IndentItemTbl indentItemTbl) {
		this.indentItemTbl = indentItemTbl;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getReturnBy() {
		return this.returnBy;
	}

	public void setReturnBy(String returnBy) {
		this.returnBy = returnBy;
	}

	public Date getReturnDate() {
		return this.returnDate;
	}

	public void setReturnDate(Date returnDate) {
		this.returnDate = returnDate;
	}

	public Date getReturnTime() {
		return this.returnTime;
	}

	public void setReturnTime(Date returnTime) {
		this.returnTime = returnTime;
	}

	public String getReturnReason() {
		return this.returnReason;
	}

	public void setReturnReason(String returnReason) {
		this.returnReason = returnReason;
	}

	public String getApprovedBy() {
		return this.approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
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

	public String getRejectedReasons() {
		return this.rejectedReasons;
	}

	public void setRejectedReasons(String rejectedReasons) {
		this.rejectedReasons = rejectedReasons;
	}

	public Set getIndentIssueItemTbls() {
		return this.indentIssueItemTbls;
	}

	public void setIndentIssueItemTbls(Set indentIssueItemTbls) {
		this.indentIssueItemTbls = indentIssueItemTbls;
	}

}