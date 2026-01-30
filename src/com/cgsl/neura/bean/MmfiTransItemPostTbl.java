package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * MmfiTransItemPostTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MmfiTransItemPostTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer itemId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private MmfiTransHeaderPostTbl mmfiTransHeaderPostTbl;
	private String postingKey;
	private Double amount;
	private String poId;
	private String generatedBy;
	private Date generatedDate;
	private MasterGlAccountTbl masterGlAccountTblRecon;
	private String taxCode;

	// Constructors
	
	public MasterGlAccountTbl getMasterGlAccountTblRecon() {
		return masterGlAccountTblRecon;
	}

	public void setMasterGlAccountTblRecon(
			MasterGlAccountTbl masterGlAccountTblRecon) {
		this.masterGlAccountTblRecon = masterGlAccountTblRecon;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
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

	public Integer getItemId() {
		return this.itemId;
	}

	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
	}

	public void setMasterProfitCenterTbl(
			MasterProfitCenterTbl masterProfitCenterTbl) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterCostCenterTbl getMasterCostCenterTbl() {
		return this.masterCostCenterTbl;
	}

	public void setMasterCostCenterTbl(MasterCostCenterTbl masterCostCenterTbl) {
		this.masterCostCenterTbl = masterCostCenterTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}

	public MmfiTransHeaderPostTbl getMmfiTransHeaderPostTbl() {
		return this.mmfiTransHeaderPostTbl;
	}

	public void setMmfiTransHeaderPostTbl(
			MmfiTransHeaderPostTbl mmfiTransHeaderPostTbl) {
		this.mmfiTransHeaderPostTbl = mmfiTransHeaderPostTbl;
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

	public String getPoId() {
		return this.poId;
	}

	public void setPoId(String poId) {
		this.poId = poId;
	}

}