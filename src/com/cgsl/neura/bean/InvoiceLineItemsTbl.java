package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * InvoiceLineItemsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class InvoiceLineItemsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer invoiceLineItemsId;
	private MasterProfitCenterTbl masterProfitCenterTbl;
	private MasterCostCenterTbl masterCostCenterTbl;
	private MasterAccountTypeTbl masterAccountTypeTbl;
	//private MasterGlAccountTbl masterGlAccountTbl;
	private InvoiceHeaderTbl invoiceHeaderTbl;
	private MasterVendorTbl masterVendorTbl;
	private String postingKey;
	private Double amount;
	private String generatedBy;
	private Date generatedDate;
	private String accountId;

	// Constructors
	
	public MasterVendorTbl getMasterVendorTbl() {
		return masterVendorTbl;
	}

	public void setMasterVendorTbl(MasterVendorTbl masterVendorTbl) {
		this.masterVendorTbl = masterVendorTbl;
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

	// Property accessors

	public Integer getInvoiceLineItemsId() {
		return this.invoiceLineItemsId;
	}

	public void setInvoiceLineItemsId(Integer invoiceLineItemsId) {
		this.invoiceLineItemsId = invoiceLineItemsId;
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

	/*public MasterGlAccountTbl getMasterGlAccountTbl() {
		return this.masterGlAccountTbl;
	}

	public void setMasterGlAccountTbl(MasterGlAccountTbl masterGlAccountTbl) {
		this.masterGlAccountTbl = masterGlAccountTbl;
	}
*/
	public InvoiceHeaderTbl getInvoiceHeaderTbl() {
		return this.invoiceHeaderTbl;
	}

	public void setInvoiceHeaderTbl(InvoiceHeaderTbl invoiceHeaderTbl) {
		this.invoiceHeaderTbl = invoiceHeaderTbl;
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

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}
	
}