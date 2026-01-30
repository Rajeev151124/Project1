package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * InvoiceHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class JournalVoucherHeaderTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String journalVoucherHeaderId;
	private MasterCurrencyTbl masterCurrencyTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterTransactionTypesTbl masterTransactionTypesTbl;
	private MasterReversibleReasonTbl masterReversibleReasonTbl;
	private Date documentDate;
	private Date postingDate;
	private Integer period;
	private Integer fiscalYear;
	private String reference;
	private Set invoiceLineItemsTbls = new HashSet(0);
	private String generatedBy;
	private Date generatedDate;
	private boolean reversibleFlag;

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

	
	public MasterCurrencyTbl getMasterCurrencyTbl() {
		return this.masterCurrencyTbl;
	}

	public String getJournalVoucherHeaderId() {
		return journalVoucherHeaderId;
	}

	public void setJournalVoucherHeaderId(String journalVoucherHeaderId) {
		this.journalVoucherHeaderId = journalVoucherHeaderId;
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

	public Set getInvoiceLineItemsTbls() {
		return this.invoiceLineItemsTbls;
	}

	public void setInvoiceLineItemsTbls(Set invoiceLineItemsTbls) {
		this.invoiceLineItemsTbls = invoiceLineItemsTbls;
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