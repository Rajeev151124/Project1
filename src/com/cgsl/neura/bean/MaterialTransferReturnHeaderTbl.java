package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MaterialTransferReturnHeaderTbl entity. @author MyEclipse Persistence Tools
 */

public class MaterialTransferReturnHeaderTbl extends ActionForm{
	// Fields
	private Long transferReturnHeaderId;
	private MasterStoreTbl masterStoreTblByFromStoreId;
	private MasterStoreTbl masterStoreTblByToStoreId;
	private String generatedBy;
	private Date generatedDate;
	private String remarks;
	private String status;
	
	
	// Property accessors
	
	
	public Long getTransferReturnHeaderId() {
		return transferReturnHeaderId;
	}
	public void setTransferReturnHeaderId(Long transferReturnHeaderId) {
		this.transferReturnHeaderId = transferReturnHeaderId;
	}
	public MasterStoreTbl getMasterStoreTblByFromStoreId() {
		return masterStoreTblByFromStoreId;
	}
	public void setMasterStoreTblByFromStoreId(
			MasterStoreTbl masterStoreTblByFromStoreId) {
		this.masterStoreTblByFromStoreId = masterStoreTblByFromStoreId;
	}
	public MasterStoreTbl getMasterStoreTblByToStoreId() {
		return masterStoreTblByToStoreId;
	}
	public void setMasterStoreTblByToStoreId(
			MasterStoreTbl masterStoreTblByToStoreId) {
		this.masterStoreTblByToStoreId = masterStoreTblByToStoreId;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}