package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * MaterialTransferIssueHeaderTbl entity. @author MyEclipse Persistence Tools
 */

public class MaterialTransferIssueHeaderTbl {

	// Fields

	private Long transferIssueHeaderId;
	private MaterialTransferHeaderTbl materialTransferHeaderTbl;
	private MasterStoreTbl masterStoreTblByFromStoreId;
	private MasterStoreTbl masterStoreTblByToStoreId;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private String remarks;
	private String fromStoreStatus;
	private String toStoreStatus;
	private Set materialTransferIssueItemTbls = new HashSet(0);
	



	// Property accessors
	
	public Long getTransferIssueHeaderId() {
		return this.transferIssueHeaderId;
	}

	

	public void setTransferIssueHeaderId(Long transferIssueHeaderId) {
		this.transferIssueHeaderId = transferIssueHeaderId;
	}

	public MaterialTransferHeaderTbl getMaterialTransferHeaderTbl() {
		return this.materialTransferHeaderTbl;
	}

	public void setMaterialTransferHeaderTbl(
			MaterialTransferHeaderTbl materialTransferHeaderTbl) {
		this.materialTransferHeaderTbl = materialTransferHeaderTbl;
	}

	public MasterStoreTbl getMasterStoreTblByFromStoreId() {
		return this.masterStoreTblByFromStoreId;
	}

	public void setMasterStoreTblByFromStoreId(
			MasterStoreTbl masterStoreTblByFromStoreId) {
		this.masterStoreTblByFromStoreId = masterStoreTblByFromStoreId;
	}

	public MasterStoreTbl getMasterStoreTblByToStoreId() {
		return this.masterStoreTblByToStoreId;
	}

	public void setMasterStoreTblByToStoreId(
			MasterStoreTbl masterStoreTblByToStoreId) {
		this.masterStoreTblByToStoreId = masterStoreTblByToStoreId;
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

	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getFromStoreStatus() {
		return this.fromStoreStatus;
	}

	public void setFromStoreStatus(String fromStoreStatus) {
		this.fromStoreStatus = fromStoreStatus;
	}

	public String getToStoreStatus() {
		return this.toStoreStatus;
	}

	public void setToStoreStatus(String toStoreStatus) {
		this.toStoreStatus = toStoreStatus;
	}

	public Set getMaterialTransferIssueItemTbls() {
		return this.materialTransferIssueItemTbls;
	}

	public void setMaterialTransferIssueItemTbls(
			Set materialTransferIssueItemTbls) {
		this.materialTransferIssueItemTbls = materialTransferIssueItemTbls;
	}

}