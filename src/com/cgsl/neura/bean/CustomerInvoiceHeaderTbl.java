package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * CustomerInvoiceHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class CustomerInvoiceHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String customerInvoiceHeaderId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterReversibleReasonTbl masterReversibleReasonTbl;
	private Date documentDate;
	private Date postingDate;
	private Integer period;
	private Integer fiscalYear;
	private String reference;
	private Date generatedDate;
	private String generatedBy;
	private boolean reversibleFlag;
	private Set customerInvoiceLineItemsTbls = new HashSet(0);

	// Constructors

	
	// Property accessors

	public String getCustomerInvoiceHeaderId() {
		return this.customerInvoiceHeaderId;
	}

	public void setCustomerInvoiceHeaderId(String customerInvoiceHeaderId) {
		this.customerInvoiceHeaderId = customerInvoiceHeaderId;
	}

	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public void setMasterCurrencyTbl(MasterCurrencyTbl masterCurrencyTbl) {
		this.masterCurrencyTbl = masterCurrencyTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterTransactionTypesTbl getMasterTransactionTypesTbl() {
		return this.masterTransactionTypesTbl;
	}

	public void setMasterTransactionTypesTbl(
			MasterTransactionTypesTbl masterTransactionTypesTbl) {
		this.masterTransactionTypesTbl = masterTransactionTypesTbl;
	}

	public Date getDocumentDate() {
		return this.documentDate;
	}

	public void setDocumentDate(Date documentDate) {
		this.documentDate = documentDate;
	}

	public Date getPostingDate() {
		return this.postingDate;
	}

	public void setPostingDate(Date postingDate) {
		this.postingDate = postingDate;
	}

	public Integer getPeriod() {
		return this.period;
	}

	public void setPeriod(Integer period) {
		this.period = period;
	}

	public Integer getFiscalYear() {
		return this.fiscalYear;
	}

	public void setFiscalYear(Integer fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public String getReference() {
		return this.reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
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

	public Set getCustomerInvoiceLineItemsTbls() {
		return this.customerInvoiceLineItemsTbls;
	}

	public void setCustomerInvoiceLineItemsTbls(Set customerInvoiceLineItemsTbls) {
		this.customerInvoiceLineItemsTbls = customerInvoiceLineItemsTbls;
	}

	public MasterReversibleReasonTbl getMasterReversibleReasonTbl() {
		return masterReversibleReasonTbl;
	}

	public void setMasterReversibleReasonTbl(
			MasterReversibleReasonTbl masterReversibleReasonTbl) {
		this.masterReversibleReasonTbl = masterReversibleReasonTbl;
	}

	public boolean isReversibleFlag() {
		return reversibleFlag;
	}

	public void setReversibleFlag(boolean reversibleFlag) {
		this.reversibleFlag = reversibleFlag;
	}
	

}