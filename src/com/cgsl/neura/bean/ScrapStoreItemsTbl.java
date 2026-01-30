package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * ScrapStoreItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class ScrapStoreItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer scrapItemId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private MasterStoreTbl masterStoreTbl;
	private String batchNo;
	private Integer returnedQuantity;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;

	// Constructors

	/** default constructor */
	public ScrapStoreItemsTbl() {
	}

	/** full constructor */
	public ScrapStoreItemsTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			MasterStoreTbl masterStoreTbl, String batchNo,
			Integer returnedQuantity, Date generatedDate, String generatedBy,
			Date generatedTime) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.masterStoreTbl = masterStoreTbl;
		this.batchNo = batchNo;
		this.returnedQuantity = returnedQuantity;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
	}

	// Property accessors

	public Integer getScrapItemId() {
		return this.scrapItemId;
	}

	public void setScrapItemId(Integer scrapItemId) {
		this.scrapItemId = scrapItemId;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public String getBatchNo() {
		return this.batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Integer getReturnedQuantity() {
		return this.returnedQuantity;
	}

	public void setReturnedQuantity(Integer returnedQuantity) {
		this.returnedQuantity = returnedQuantity;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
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

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

}