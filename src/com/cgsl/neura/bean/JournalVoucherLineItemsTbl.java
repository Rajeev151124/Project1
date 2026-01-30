package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * InvoiceLineItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class JournalVoucherLineItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer journalVoucherLineItemsId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterAccountTypeTbl masterAccountTypeTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private JournalVoucherHeaderTbl journalVoucherHeaderTbl;
	private String postingKey;
	private Double amount;
	private String generatedBy;
	private Date generatedDate;

	// Constructors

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

	
	// Property accessors

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public Integer getJournalVoucherLineItemsId() {
		return journalVoucherLineItemsId;
	}

	public void setJournalVoucherLineItemsId(Integer journalVoucherLineItemsId) {
		this.journalVoucherLineItemsId = journalVoucherLineItemsId;
	}
	
	public JournalVoucherHeaderTbl getJournalVoucherHeaderTbl() {
		return journalVoucherHeaderTbl;
	}

	public void setJournalVoucherHeaderTbl(
			JournalVoucherHeaderTbl journalVoucherHeaderTbl) {
		this.journalVoucherHeaderTbl = journalVoucherHeaderTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterAccountTypeTbl getMasterAccountTypeTbl() {
		return this.masterAccountTypeTbl;
	}

	public void setMasterAccountTypeTbl(
			MasterAccountTypeTbl masterAccountTypeTbl) {
		this.masterAccountTypeTbl = masterAccountTypeTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	

	public String getPostingKey() {
		return this.postingKey;
	}

	public void setPostingKey(String postingKey) {
		this.postingKey = postingKey;
	}

	public Double getAmount() {
		return this.amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
}