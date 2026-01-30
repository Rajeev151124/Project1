package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CssdStoreTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CssdStoreTbl extends ActionForm {
	// Fields

	private Long cssdStoreId;
	private MasterSetTbl masterSetTbl;
	private Long quantity;
	private String batchNo;
	private Date expiryDate;
	private String generatedBy;
	private Date generatedDate;
	private String status;

	

	// Property accessors

	public Long getCssdStoreId() {
		return this.cssdStoreId;
	}

	public void setCssdStoreId(Long cssdStoreId) {
		this.cssdStoreId = cssdStoreId;
	}

	public MasterSetTbl getMasterSetTbl() {
		return this.masterSetTbl;
	}

	public void setMasterSetTbl(MasterSetTbl masterSetTbl) {
		this.masterSetTbl = masterSetTbl;
	}

	public Long getQuantity() {
		return this.quantity;
	}

	public void setQuantity(Long quantity) {
		this.quantity = quantity;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Date getExpiryDate() {
		return this.expiryDate;
	}

	public void setExpiryDate(Date expiryDate) {
		this.expiryDate = expiryDate;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
}