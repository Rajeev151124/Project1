package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * CustomerInvoiceLineItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CustomerInvoiceLineItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer customerInvoiceLineItemsId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterAccountTypeTbl masterAccountTypeTbl;
	private CustomerInvoiceHeaderTbl customerInvoiceHeaderTbl;
	private MasterGlAccountTbl masterGlAccountTbl;
	private String postingKey;
	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	private Double amount;
	private String generatedBy;
	private Date generatedDate;
	private String accountId;

	// Constructors

	/** default constructor */
	public CustomerInvoiceLineItemsTbl() {
	}

	/** full constructor */
	public CustomerInvoiceLineItemsTbl(
			MasterProfitCenterTbl masterProfitCenterTbl,
			MasterCostCenterTbl masterCostCenterTbl,
			MasterAccountTypeTbl masterAccountTypeTbl,
			CustomerInvoiceHeaderTbl customerInvoiceHeaderTbl,
			MasterGlAccountTbl masterGlAccountTbl, String postingKey,
			Double amount, String generatedBy, Date generatedDate) {
		this.masterProfitCenterTbl = masterProfitCenterTbl;
		this.masterCostCenterTbl = masterCostCenterTbl;
		this.masterAccountTypeTbl = masterAccountTypeTbl;
		this.customerInvoiceHeaderTbl = customerInvoiceHeaderTbl;
		this.masterGlAccountTbl = masterGlAccountTbl;
		this.postingKey = postingKey;
		this.amount = amount;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
	}

	// Property accessors

	public Integer getCustomerInvoiceLineItemsId() {
		return this.customerInvoiceLineItemsId;
	}

	public void setCustomerInvoiceLineItemsId(Integer customerInvoiceLineItemsId) {
		this.customerInvoiceLineItemsId = customerInvoiceLineItemsId;
	}

	public MasterProfitCenterTbl getMasterProfitCenterTbl() {
		return this.masterProfitCenterTbl;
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

	public CustomerInvoiceHeaderTbl getCustomerInvoiceHeaderTbl() {
		return this.customerInvoiceHeaderTbl;
	}

	public void setCustomerInvoiceHeaderTbl(
			CustomerInvoiceHeaderTbl customerInvoiceHeaderTbl) {
		this.customerInvoiceHeaderTbl = customerInvoiceHeaderTbl;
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

}