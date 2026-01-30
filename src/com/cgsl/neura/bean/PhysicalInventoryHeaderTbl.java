package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * PhysicalInventoryHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PhysicalInventoryHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String physicalInventoryId;
	private MasterLocationTbl masterLocationTbl;
	private MasterStoreTbl masterStoreTbl;
	private Date documentDate;
	private Date plannedDate;
	private Short postingBlock;
	private String generatedBy;
	private Date generatedDate;
	private Date countDate;
	
	// Constructors

	public String getPhysicalInventoryId() {
		return this.physicalInventoryId;
	}

	public void setPhysicalInventoryId(String physicalInventoryId) {
		this.physicalInventoryId = physicalInventoryId;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public MasterStoreTbl getMasterStoreTbl() {
		return this.masterStoreTbl;
	}

	public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
		this.masterStoreTbl = masterStoreTbl;
	}

	public Date getDocumentDate() {
		return this.documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public Date getPlannedDate() {
		return this.plannedDate;
	}

	public void setPlannedDate(Date plannedDate) {
		this.plannedDate = plannedDate;
	}

	public Short getPostingBlock() {
		return this.postingBlock;
	}

	public void setPostingBlock(Short postingBlock) {
		this.postingBlock = postingBlock;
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

	public Date getCountDate() {
		return countDate;
	}

	public void setCountDate(Date countDate) {
		this.countDate = countDate;
	}	
	
}